package com.spring.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class EmployeeValidator implements ConstraintValidator<EmplyoeeValidation,String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        if(value==null)return false;
        List<String> roles = List.of("USER","ADMIN");
        return roles.contains(value);
    }
}
