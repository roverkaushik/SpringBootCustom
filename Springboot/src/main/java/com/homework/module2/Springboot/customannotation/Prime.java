package com.homework.module2.Springboot.customannotation;

import com.homework.module2.Springboot.service.PrimeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PrimeValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Prime {
    String message() default "Not a prime number";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
