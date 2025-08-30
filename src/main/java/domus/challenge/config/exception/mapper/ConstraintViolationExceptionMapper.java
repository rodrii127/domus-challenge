package domus.challenge.config.exception.mapper;

import java.util.List;

import domus.challenge.config.exception.type.ApiError;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import static jakarta.ws.rs.core.Response.Status.BAD_REQUEST;

@Provider
public class ConstraintViolationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    private static final String TITLE = "DOMUS-BAD_REQUEST_EXCEPTION";
    private static final String CODE = "domus.constraints-violation.error";
    private static final String STATUS_CODE = String.valueOf(BAD_REQUEST.getStatusCode());

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        List<String> errors = exception.getConstraintViolations().stream().map(ConstraintViolation::getMessage).toList();
        ApiError apiError = new ApiError(STATUS_CODE, TITLE, CODE, errors);
        return Response.status(BAD_REQUEST).entity(apiError).build();
    }
}