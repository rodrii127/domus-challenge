package domus.challenge.resource.implementation;

import org.springframework.stereotype.Component;
import domus.challenge.model.request.DirectorsSearchRequestDTO;
import domus.challenge.model.response.DirectorsSearchResponseDTO;
import domus.challenge.resource.BaseResource;
import domus.challenge.resource.definition.MovieResourceDefinition;
import domus.challenge.service.MovieService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Validator;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

@Tag(name = "Movies Resource", description = "Provides operations related to movies retrieval and management.")
@Path("/movies")
@Component
public class MoviesResource extends BaseResource implements MovieResourceDefinition {

    private final MovieService movieService;

    public MoviesResource(Validator validator, MovieService movieService) {
        super(validator);
        this.movieService = movieService;
    }

    @Override
    @GET
    @Path("/directors")
    public Response retrieveMoviesDirectors(@QueryParam(THRESHOLD_PARAM) String threshold) {
        DirectorsSearchRequestDTO requestDTO = new DirectorsSearchRequestDTO(threshold);
        super.validate(requestDTO);
        DirectorsSearchResponseDTO responseDTO = movieService.retrieveMoviesDirectors(requestDTO);
        return Response.ok(responseDTO).build();
    }
}