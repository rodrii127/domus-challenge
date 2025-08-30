package domus.challenge.resource;

import java.util.Set;

import org.springframework.util.CollectionUtils;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import jakarta.validation.constraints.NotNull;

/**
 * Base class with commons operation executed by resources.
 */
public abstract class BaseResource {

    private final Validator validator;

    public BaseResource(Validator validator) {
        this.validator = validator;
    }

    protected void validate(@NotNull Object request) {
        Set<ConstraintViolation<Object>> constraintViolations = this.validator.validate(request);
        if (!CollectionUtils.isEmpty(constraintViolations)) {
            throw new ConstraintViolationException(constraintViolations);
        }
    }
}