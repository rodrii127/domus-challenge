package domus.challenge.config.exception.type;

import java.util.List;

/**
 * Abstract base class for all internal exceptions.
 */
public abstract class BaseException extends RuntimeException {

    private final String code;
    private final List<String> errors;

    /**
     * Builds an {@link BaseException} with given code.
     */
    public BaseException(String code) {
        super(code);
        this.code = code;
        this.errors = null;
    }

    /**
     * Builds an {@link BaseException} with given code and one error.
     */
    public BaseException(String code, String error) {
        super(code);
        this.code = code;
        this.errors = List.of(error);
    }

    /**
     * Builds an {@link BaseException} with given code and list of errors.
     */
    public BaseException(String code, List<String> errors) {
        super(code);
        this.code = code;
        this.errors = errors;
    }

    public String getCode() {
        return code;
    }

    public List<String> getErrors() {
        return errors;
    }
}
