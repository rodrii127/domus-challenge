package domus.challenge.model.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Record class that represents response from external provider with movies released after 2010.
 */
public record MoviesSearchResponse(

    @JsonProperty("page")
    Integer page,

    @JsonProperty("total_pages")
    Integer totalPages,

    @JsonProperty("per_page")
    Integer results,

    @JsonProperty("total")
    Integer totalResults,

    @JsonProperty("data")
    List<Movies> movies
) {
}