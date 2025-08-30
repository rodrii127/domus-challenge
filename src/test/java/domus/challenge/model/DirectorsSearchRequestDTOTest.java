package domus.challenge.model;

import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import domus.challenge.BaseTest;
import domus.challenge.model.request.DirectorsSearchRequestDTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DirectorsSearchRequestDTOTest extends BaseTest {

    @Autowired
    private Validator validator;

    @Test
    void shouldPassValidationWithValidThreshold() {
        DirectorsSearchRequestDTO requestDTO = new DirectorsSearchRequestDTO("1");

        Set<ConstraintViolation<DirectorsSearchRequestDTO>> violations = validator.validate(requestDTO);
        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldThrowErrorWhenThresholdIsEmpty() {
        DirectorsSearchRequestDTO requestDTO = new DirectorsSearchRequestDTO("");

        Set<ConstraintViolation<DirectorsSearchRequestDTO>> violations = validator.validate(requestDTO);
        assertTrue(violations.stream()
            .map(ConstraintViolation::getMessage)
            .collect(Collectors.toSet())
            .contains("domus.directors-search-request.threshold.not-empty"));
    }

    @Test
    void shouldThrowErrorWhenThresholdIsNonNumeric() {
        DirectorsSearchRequestDTO requestDTO = new DirectorsSearchRequestDTO("ABC");

        Set<ConstraintViolation<DirectorsSearchRequestDTO>> violations = validator.validate(requestDTO);
        assertTrue(violations.stream()
            .map(ConstraintViolation::getMessage)
            .collect(Collectors.toSet())
            .contains("domus.directors-search-request.threshold.not-numeric"));
    }

    @Test
    void shouldThrowErrorWhenThresholdIsLowerThanZero() {
        DirectorsSearchRequestDTO requestDTO = new DirectorsSearchRequestDTO("-1");

        Set<ConstraintViolation<DirectorsSearchRequestDTO>> violations = validator.validate(requestDTO);
        assertTrue(violations.stream()
            .map(ConstraintViolation::getMessage)
            .collect(Collectors.toSet())
            .contains("domus.directors-search-request.threshold.min-value"));
    }
}