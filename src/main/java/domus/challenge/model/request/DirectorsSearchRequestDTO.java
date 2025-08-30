package domus.challenge.model.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

/**
 * DTO record class that represents request to retrieve available directors that meet certain search criteria.
 */
public record DirectorsSearchRequestDTO(

    @NotEmpty(message = "domus.directors-search-request.threshold.not-empty")
    @Pattern(regexp = "\\d+", message = "domus.directors-search-request.threshold.not-numeric")
    @Min(value = 0, message = "domus.directors-search-request.threshold.min-value")
    String threshold
) {
    public Integer getThresholdAsNumeric() {
        return Integer.parseInt(threshold);
    }
}