package com.example.core_service.common.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.stream.Collectors;

public class EnumValueValidator implements ConstraintValidator<ValidEnum, String> {

    private Enum<?>[] constants;

    @Override
    public void initialize(ValidEnum annotation) {
        this.constants = annotation.enumClass().getEnumConstants();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // let @NotNull / @NotBlank handle null
        }

        boolean valid = Arrays.stream(constants).anyMatch(e -> e.name().equals(value));

        if (!valid) {
            String allowed = Arrays.stream(constants)
                    .map(Enum::name)
                    .collect(Collectors.joining(", "));

            context.disableDefaultConstraintViolation();
            context
                    .buildConstraintViolationWithTemplate("Invalid value '" + value + "'. Allowed values: " + allowed)
                    .addConstraintViolation();
        }
        return valid;
    }
}