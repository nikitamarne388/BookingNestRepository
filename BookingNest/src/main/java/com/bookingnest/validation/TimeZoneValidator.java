package com.bookingnest.validation;

import com.bookingnest.validation.bean.ValidTimeZone;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.ZoneId;

public class TimeZoneValidator  implements ConstraintValidator<ValidTimeZone, String> {

    @Override
    public boolean isValid(String timezone, ConstraintValidatorContext constraintValidatorContext) {

        if(timezone == null || timezone.isBlank()) {
            return true;
        }

        try{
            ZoneId.of(timezone);
            return true;
        }catch (Exception ex){
            return false;
        }
    }
}
