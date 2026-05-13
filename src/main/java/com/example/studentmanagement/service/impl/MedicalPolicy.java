package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.PolicyContext;
import com.example.studentmanagement.model.ValidationResult;
import com.example.studentmanagement.service.RegistrationPolicy;

@Component
public class MedicalPolicy implements RegistrationPolicy {
    private static final int MAX_COURSES = 3;

    @Override
    public ValidationResult validate(PolicyContext context) {
        // Medical students can enroll in maximum 3 courses
        if (context.getCurrentEnrollmentCount() >= MAX_COURSES) {
            return ValidationResult.failure(
                "Medical students cannot enroll in more than " + MAX_COURSES + " courses",
                getDepartment()
            );
        }
        
        return ValidationResult.success(getDepartment());
    }

    @Override
    public String getDepartment() {
        return "MEDICAL";
    }

    @Override
    public String getDescription() {
        return "Medical Department Policy - Maximum " + MAX_COURSES + " courses allowed";
    }
}
