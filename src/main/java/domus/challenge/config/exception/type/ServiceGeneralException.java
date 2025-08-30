package domus.challenge.config.exception.type;

import java.io.Serial;
import java.util.List;

/**
 * This exception represents an unhandled or unidentified error during the execution of the service.
 */
public class ServiceGeneralException extends BaseException {

    @Serial
    private static final long serialVersionUID = -6406711070461291762L;

    /**
     * Builds an {@link ServiceGeneralException} with given code.
     */
    public ServiceGeneralException(String code) {
        super(code);
    }

    /**
     * Builds an {@link ServiceGeneralException} with given code and one error.
     */
    public ServiceGeneralException(String code, String error) {
        super(code, error);
    }

    /**
     * Builds an {@link ServiceGeneralException} with given code and a list of errors.
     */
    public ServiceGeneralException(String code, List<String> errors) {
        super(code, errors);
    }
}