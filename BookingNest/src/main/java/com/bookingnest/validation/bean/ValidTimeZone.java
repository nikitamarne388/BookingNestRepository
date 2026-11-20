package com.bookingnest.validation.bean;


import com.bookingnest.validation.TimeZoneValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = TimeZoneValidator.class)
@Target({
        ElementType.FIELD,
        ElementType.PARAMETER
})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidTimeZone {

    String message() default "Invalid timezone identifier.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
