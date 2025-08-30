package domus.challenge.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Record class that represents a movie.
 */
public record Movies(

    @JsonProperty("Title")
    String title,

    @JsonProperty("Year")
    String year,

    @JsonProperty("Rated")
    String rated,

    @JsonProperty("Released")
    String released,

    @JsonProperty("Runtime")
    String runtime,

    @JsonProperty("Genre")
    String genre,

    @JsonProperty("Director")
    String director,

    @JsonProperty("Writer")
    String writer,

    @JsonProperty("Actors")
    String actors
) {
}