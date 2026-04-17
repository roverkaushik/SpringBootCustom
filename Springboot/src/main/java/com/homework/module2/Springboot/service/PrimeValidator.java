package com.homework.module2.Springboot.service;

import com.homework.module2.Springboot.customannotation.Prime;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeValidator implements ConstraintValidator<Prime, Integer> {
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {

        if (value == null || value < 2) return false;

        for (int i = 2; i <= Math.sqrt(value); i++) {
            if (value % i == 0) return false;
        }
        return true;
    }
}
