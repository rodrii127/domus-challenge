package domus.challenge.config.exception.mapper;

import domus.challenge.config.exception.type.ApiError;
import domus.challenge.config.exception.type.BadRequestException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import static jakarta.ws.rs.core.Response.Status.BAD_REQUEST;

@Provider
public class BadRequestExceptionMapper implements ExceptionMapper<BadRequestException> {

    private static final String TITLE = "DOMUS-BAD_REQUEST_EXCEPTION";
    private static final String STATUS_CODE = String.valueOf(BAD_REQUEST.getStatusCode());

    @Override
    public Response toResponse(BadRequestException exception) {
        ApiError apiError = new ApiError(STATUS_CODE, TITLE, exception.getCode(), exception.getErrors());
        return Response.status(BAD_REQUEST).entity(apiError).build();
    }
}