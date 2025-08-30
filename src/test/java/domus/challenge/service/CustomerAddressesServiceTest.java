package domus.challenge.service;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.util.CollectionUtils;
import com.github.tomakehurst.wiremock.stubbing.Scenario;
import domus.challenge.BaseTest;
import domus.challenge.config.exception.type.BadRequestException;
import domus.challenge.config.exception.type.ServiceGeneralException;
import domus.challenge.model.request.DirectorsSearchRequestDTO;
import domus.challenge.model.response.DirectorsSearchResponseDTO;
import domus.challenge.service.external.MovieServiceCall;
import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static jakarta.ws.rs.core.HttpHeaders.CONTENT_TYPE;
import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;
import static jakarta.ws.rs.core.Response.Status.OK;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@ExtendWith(MockitoExtension.class)
public class CustomerAddressesServiceTest extends BaseTest {

    private static final String SEARCH_MOVIES_PATH = "/api/movies/search";

    @Autowired
    private MovieService movieService;

    @Autowired
    private MovieServiceCall movieServiceCall;

    @Test
    public void shouldSuccessfullyRetrieveDirectorsWithThresholdAsOne() {
        stubForSuccessMoviesSearch();

        DirectorsSearchResponseDTO responseDTO = movieService.retrieveMoviesDirectors(new DirectorsSearchRequestDTO("1"));
        assertNotNull(responseDTO);
        assertFalse(CollectionUtils.isEmpty(responseDTO.directors()));
        assertEquals(6, responseDTO.directors().size());
        assertEquals("Clint Eastwood", responseDTO.directors().getFirst());
        assertEquals("Woody Allen", responseDTO.directors().getLast());
    }

    @Test
    public void shouldSuccessfullyRetrieveDirectorsWithThresholdAsSix() {
        stubForSuccessMoviesSearch();

        DirectorsSearchResponseDTO responseDTO = movieService.retrieveMoviesDirectors(new DirectorsSearchRequestDTO("6"));
        assertNotNull(responseDTO);
        assertFalse(CollectionUtils.isEmpty(responseDTO.directors()));
        assertEquals(1, responseDTO.directors().size());
        assertEquals("Woody Allen", responseDTO.directors().getFirst());
    }

    @Test
    public void shouldThrowErrorWhenSearchMoviesThrowsInternalServerException() {
        stubForErrorSearchMovies(INTERNAL_SERVER_ERROR);

        ServiceGeneralException exception = assertThrows(ServiceGeneralException.class, () -> movieService.retrieveMoviesDirectors(new DirectorsSearchRequestDTO("1")));
        assertEquals("domus.movie-service.search-movie.error", exception.getCode());
    }

    @Test
    public void shouldThrowErrorWhenSearchMoviesThrowsBadRequestException() {
        stubForErrorSearchMovies(BAD_REQUEST);

        BadRequestException exception = assertThrows(BadRequestException.class, () -> movieService.retrieveMoviesDirectors(new DirectorsSearchRequestDTO("1")));
        assertEquals("domus.movie-service.search-movie.error", exception.getCode());
    }

    public void stubForSuccessMoviesSearch() {
        stubFor(get(urlPathEqualTo(SEARCH_MOVIES_PATH))
            .inScenario("movies-search")
            .whenScenarioStateIs(Scenario.STARTED)
            .willReturn(aResponse()
                .withStatus(OK.getStatusCode())
                .withHeader(CONTENT_TYPE, APPLICATION_JSON)
                .withBodyFile("searchMoviesPageOne.json"))
            .willSetStateTo("second-movies-search"));
        stubFor(get(urlPathEqualTo(SEARCH_MOVIES_PATH))
            .inScenario("movies-search")
            .whenScenarioStateIs("second-movies-search")
            .willReturn(aResponse()
                .withStatus(OK.getStatusCode())
                .withHeader(CONTENT_TYPE, APPLICATION_JSON)
                .withBodyFile("searchMoviesPageTwo.json"))
            .willSetStateTo("third-movies-search"));
        stubFor(get(urlPathEqualTo(SEARCH_MOVIES_PATH))
            .inScenario("movies-search")
            .whenScenarioStateIs("third-movies-search")
            .willReturn(aResponse()
                .withStatus(OK.getStatusCode())
                .withHeader(CONTENT_TYPE, APPLICATION_JSON)
                .withBodyFile("searchMoviesPageThree.json")));
    }

    public void stubForErrorSearchMovies(HttpStatus status) {
        stubFor(get(urlPathEqualTo(SEARCH_MOVIES_PATH))
            .willReturn(aResponse()
                .withHeader(CONTENT_TYPE, APPLICATION_JSON)
                .withStatus(status.value())));
    }
}
