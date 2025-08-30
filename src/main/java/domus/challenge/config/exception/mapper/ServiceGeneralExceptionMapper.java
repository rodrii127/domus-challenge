package domus.challenge.config.exception.mapper;

import domus.challenge.config.exception.type.ApiError;
import domus.challenge.config.exception.type.ServiceGeneralException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import static jakarta.ws.rs.core.Response.Status.INTERNAL_SERVER_ERROR;

@Provider
public class ServiceGeneralExceptionMapper implements ExceptionMapper<ServiceGeneralException> {

    private static final String TITLE = "DOMUS-INTERNAL_SERVER_ERROR";
    private static final String STATUS_CODE = String.valueOf(INTERNAL_SERVER_ERROR.getStatusCode());

    @Override
    public Response toResponse(ServiceGeneralException exception) {
        ApiError apiError = new ApiError(STATUS_CODE, TITLE, exception.getCode(), exception.getErrors());
        return Response.status(INTERNAL_SERVER_ERROR).entity(apiError).build();
    }
}