package com.example.studentmanagement.service;

import com.example.studentmanagement.model.PolicyContext;
import com.example.studentmanagement.model.ValidationResult;

public interface PolicyEngine {
    /**
     * Validate registration against the appropriate department policy
     * @param context The policy context containing student and course information
     * @return ValidationResult indicating whether registration is allowed
     */
    ValidationResult validateRegistration(PolicyContext context);
}
