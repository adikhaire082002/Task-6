package com.example.task6.CustomValidators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class phoneValidator
        implements ConstraintValidator<ValidPhoneNo, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null || value.isBlank()) {
            return false;
        }
        if(value.length() == 10) {
            if(value.matches("[6-9][0-9]{9}+")){
                return true;
            }
        }
        return false;
    }
}
