package domus.challenge.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;

import org.springframework.stereotype.Service;
import domus.challenge.config.exception.type.ServiceGeneralException;
import domus.challenge.model.request.DirectorsSearchRequestDTO;
import domus.challenge.model.response.DirectorsSearchResponseDTO;
import domus.challenge.model.response.MoviesSearchResponse;
import domus.challenge.service.external.MovieServiceCall;
import static domus.challenge.service.external.MovieServiceCall.SEARCH_MOVIE_ERROR_CODE;
import static org.apache.commons.lang3.math.NumberUtils.INTEGER_ONE;
import static org.apache.commons.lang3.math.NumberUtils.INTEGER_ZERO;

/**
 * Service class to operate over movies.
 */
@Service
public class MovieService {

    private final MovieServiceCall movieServiceCall;

    public MovieService(MovieServiceCall movieServiceCall) {
        this.movieServiceCall = movieServiceCall;
    }

    /**
     * Retrieves movies directors who meet given search criteria.
     *
     * @param requestDTO DTO request with search criteria.
     * @return a list of directors who meet given search criteria.
     */
    public DirectorsSearchResponseDTO retrieveMoviesDirectors(DirectorsSearchRequestDTO requestDTO) {
        Map<String, Integer> directorsApparitionQuantity = countDirectorsOccurrences();

        List<String> directors = filterDirectorsByThreshold(directorsApparitionQuantity, requestDTO.getThresholdAsNumeric());
        return new DirectorsSearchResponseDTO(directors);
    }

    /**
     * Retrieves a map with directors name as key and movies apparitions as value.
     */
    private Map<String, Integer> countDirectorsOccurrences() {
        Map<String, Integer> directorsApparitionQuantity = new HashMap<>();

        int pageNumber = INTEGER_ONE;
        MoviesSearchResponse moviesSearchResponse = movieServiceCall.searchMovies(pageNumber);
        validateSearchMoviesResponse(moviesSearchResponse);

        populateDirectorsApparitionsQuantity(directorsApparitionQuantity, moviesSearchResponse);
        while (moviesSearchResponse.totalPages() > pageNumber) {
            pageNumber++;
            moviesSearchResponse = movieServiceCall.searchMovies(pageNumber);
            validateSearchMoviesResponse(moviesSearchResponse);
            populateDirectorsApparitionsQuantity(directorsApparitionQuantity, moviesSearchResponse);
        }
        return directorsApparitionQuantity;
    }

    /**
     * Validates if a {@link MoviesSearchResponse} is valid.
     *
     * @throws ServiceGeneralException if the response is not valid.
     */
    private void validateSearchMoviesResponse(MoviesSearchResponse moviesSearchResponse) {
        if (Objects.isNull(moviesSearchResponse)) {
            throw new ServiceGeneralException(SEARCH_MOVIE_ERROR_CODE);
        }
    }

    /**
     * Populates given directors map with apparitions from new search movies response.
     *
     * @param directorsApparitionQuantity map with directors names as key and apparition quantity as key.
     * @param moviesSearchResponse        response from external API.
     */
    private void populateDirectorsApparitionsQuantity(Map<String, Integer> directorsApparitionQuantity, MoviesSearchResponse moviesSearchResponse) {
        Optional.ofNullable(moviesSearchResponse)
            .map(MoviesSearchResponse::movies)
            .stream()
            .flatMap(Collection::stream)
            .filter(Objects::nonNull)
            .filter(movie -> StringUtils.isNotEmpty(movie.director()))
            .forEach(movie -> {
                String directorName = movie.director();
                directorsApparitionQuantity.put(directorName, directorsApparitionQuantity.getOrDefault(directorName, INTEGER_ZERO) + INTEGER_ONE);
            });
    }

    /**
     * Filter directors from external movies response by given threshold by user.
     *
     * @param directorsApparitionQuantity Quantity of apparitions in movies per director.
     * @param threshold                   min value of apparition expected.
     * @return a list of directors filter by threshold.
     */
    private List<String> filterDirectorsByThreshold(Map<String, Integer> directorsApparitionQuantity, Integer threshold) {
        return directorsApparitionQuantity.entrySet().stream()
            .filter(directorApparitionQuantity -> directorApparitionQuantity.getValue() > threshold)
            .map(Map.Entry::getKey)
            .sorted()
            .toList();
    }
}