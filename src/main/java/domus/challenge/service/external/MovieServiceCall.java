package domus.challenge.service.external;

import java.net.URI;
import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;
import domus.challenge.config.exception.type.BadRequestException;
import domus.challenge.config.exception.type.ServiceGeneralException;
import domus.challenge.model.response.MoviesSearchResponse;
import reactor.core.publisher.Mono;
import static org.apache.commons.lang3.StringUtils.EMPTY;
import static org.springframework.http.MediaType.APPLICATION_JSON;

/**
 * Service class to call external movies APIs.
 */
@Service
public class MovieServiceCall {

    private static final Logger LOG = LoggerFactory.getLogger(MovieServiceCall.class);
    private static final String PAGE_PARAM = "page";
    private static final String LOG_BODY = "An error has occurred executing movies search with error: {}";
    public static final String SEARCH_MOVIE_ERROR_CODE = "domus.movie-service.search-movie.error";

    private final WebClient moviesWebClient;

    public MovieServiceCall(WebClient moviesWebClient) {
        this.moviesWebClient = moviesWebClient;
    }

    /**
     * Search movies in external API.
     *
     * @param pageNumber number of page used for request.
     * @return a list of paginated movies.
     */
    public MoviesSearchResponse searchMovies(int pageNumber) {
        return moviesWebClient.get()
            .uri(uriBuilder -> buildSearchMoviesUri(uriBuilder, pageNumber))
            .accept(APPLICATION_JSON)
            .retrieve()
            .onStatus(HttpStatusCode::is4xxClientError, handleBadRequestError())
            .onStatus(HttpStatusCode::is5xxServerError, handleInternalServerError())
            .bodyToMono(MoviesSearchResponse.class)
            .doOnSubscribe(subscription -> LOG.debug("Searching movies in page {}", pageNumber))
            .doOnSuccess(response -> LOG.debug("Movies successfully retrieved in page {} with {} results", pageNumber, response.results()))
            .doOnError(exception -> logSearchMoviesError(exception.getMessage()))
            .block();
    }

    /**
     * Builds search movies URI based on given search criteria.
     */
    private URI buildSearchMoviesUri(UriBuilder uriBuilder, int pageNumber) {
        return uriBuilder.queryParam(PAGE_PARAM, pageNumber).build();
    }

    /**
     * Method executed when a 4xx error occurs in movies search.
     * It is responsible to log the error and throw an appropriated error.
     */
    private Function<ClientResponse, Mono<? extends Throwable>> handleBadRequestError() {
        return clientResponse -> clientResponse.bodyToMono(String.class)
            .defaultIfEmpty(EMPTY)
            .flatMap(body -> {
                logSearchMoviesError(body);
                return Mono.error(new BadRequestException(SEARCH_MOVIE_ERROR_CODE, body));
            });
    }

    /**
     * Method executed when a 5xx error occurs in movies search.
     * It is responsible to log the error and throw an appropriated error.
     */
    private Function<ClientResponse, Mono<? extends Throwable>> handleInternalServerError() {
        return clientResponse -> clientResponse.bodyToMono(String.class)
            .defaultIfEmpty(EMPTY)
            .flatMap(body -> {
                logSearchMoviesError(body);
                return Mono.error(new ServiceGeneralException(SEARCH_MOVIE_ERROR_CODE, body));
            });
    }

    /**
     * Logs any error occurred in movies search.
     */
    private void logSearchMoviesError(String error) {
        LOG.error(LOG_BODY, error);
    }
}