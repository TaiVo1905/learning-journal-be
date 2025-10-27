package com.example.spagts_be.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidImageTypeValidator.class)
public @interface ValidImageType {

    String message() default "Invalid image file type. Only PNG, JPEG, and GIF are allowed.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
