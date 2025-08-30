package domus.challenge.config.exception.type;

import java.io.Serial;
import java.util.List;

/**
 * This Exception represents an error regarding input parameters during a request.
 */
public class BadRequestException extends BaseException {

    @Serial
    private static final long serialVersionUID = -995685598998690478L;

    /**
     * Builds an {@link BadRequestException} with given code and one error.
     */
    public BadRequestException(String code, String error) {
        super(code, error);
    }

    /**
     * Builds an {@link BadRequestException} with given code and a list of errors.
     */
    public BadRequestException(String code, List<String> errors) {
        super(code, errors);
    }
}
