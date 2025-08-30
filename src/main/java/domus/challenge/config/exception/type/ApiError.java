package domus.challenge.config.exception.type;

import java.util.List;

/**
 * Record for declaring api error details.
 */
public record ApiError(

    String status,
    String title,
    String code,
    List<String> errors
) {
}