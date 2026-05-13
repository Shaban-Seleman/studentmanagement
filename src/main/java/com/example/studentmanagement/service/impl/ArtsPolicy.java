package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.PolicyContext;
import com.example.studentmanagement.model.ValidationResult;
import com.example.studentmanagement.service.RegistrationPolicy;

@Component
public class ArtsPolicy implements RegistrationPolicy {

    @Override
    public ValidationResult validate(PolicyContext context) {
        // Arts department does not allow weekend classes
        if (context.getCourse().isWeekendClass()) {
            return ValidationResult.failure(
                "Arts department does not allow weekend classes",
                getDepartment()
            );
        }
        
        return ValidationResult.success(getDepartment());
    }

    @Override
    public String getDepartment() {
        return "ARTS";
    }

    @Override
    public String getDescription() {
        return "Arts Department Policy - No weekend classes allowed";
    }
}
