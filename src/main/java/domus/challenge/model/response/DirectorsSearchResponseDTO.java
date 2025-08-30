package domus.challenge.model.response;

import java.util.List;

/**
 * DTO record class that represents response with directors that meet given search criteria.
 */
public record DirectorsSearchResponseDTO(

    List<String> directors
) {
}