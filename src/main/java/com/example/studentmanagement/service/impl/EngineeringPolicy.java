package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.PolicyContext;
import com.example.studentmanagement.model.ValidationResult;
import com.example.studentmanagement.service.RegistrationPolicy;

@Component
public class EngineeringPolicy implements RegistrationPolicy {
    private static final int MAX_COURSES = 5;

    @Override
    public ValidationResult validate(PolicyContext context) {
        // Engineering students can enroll in maximum 5 courses
        if (context.getCurrentEnrollmentCount() >= MAX_COURSES) {
            return ValidationResult.failure(
                "Engineering students cannot enroll in more than " + MAX_COURSES + " courses",
                getDepartment()
            );
        }
        
        return ValidationResult.success(getDepartment());
    }

    @Override
    public String getDepartment() {
        return "ENGINEERING";
    }

    @Override
    public String getDescription() {
        return "Engineering Department Policy - Maximum " + MAX_COURSES + " courses allowed";
    }
}
