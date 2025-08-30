package domus.challenge.resource.definition;

import domus.challenge.config.exception.type.ApiError;
import domus.challenge.model.response.DirectorsSearchResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

/**
 * Defines the operations to retrieve and manage movies.
 */
public interface MovieResourceDefinition {

    String THRESHOLD_PARAM = "threshold";

    @Operation(summary = "Retrieves movies directors who meet certain search criteria")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Directors successfully retrieved", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = DirectorsSearchResponseDTO.class))}),
        @ApiResponse(responseCode = "400", description = "The request contains missing or invalid information", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class))}),
        @ApiResponse(responseCode = "401", description = "The request is not validly authenticated", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class))}),
        @ApiResponse(responseCode = "403", description = "The client is not authorized for using this operation", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class))}),
        @ApiResponse(responseCode = "404", description = "The resource was not found", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class))}),
        @ApiResponse(responseCode = "500", description = "There was an error during the execution of the service", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class))}),
        @ApiResponse(responseCode = "503", description = "Service not available", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class))})})
    Response retrieveMoviesDirectors(@Parameter(description = "Threshold value of movies repetition per director", required = true) @QueryParam(THRESHOLD_PARAM) String threshold);
}