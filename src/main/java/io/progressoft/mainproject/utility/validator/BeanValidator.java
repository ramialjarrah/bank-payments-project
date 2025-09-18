package io.progressoft.mainproject.utility.validator;

import jakarta.validation.*;

import java.util.Set;
public class BeanValidator {
    private static final Validator validator =
            Validation.buildDefaultValidatorFactory().getValidator();

    public static <T> void validate(T object) {
        if (object == null) {
            throw new ConstraintViolationException("Validated object cannot be null", Set.of());
        }

        Set<ConstraintViolation<T>> violations = validator.validate(object);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }
}
