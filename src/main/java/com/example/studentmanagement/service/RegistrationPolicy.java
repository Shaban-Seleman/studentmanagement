package com.example.studentmanagement.service;

import com.example.studentmanagement.model.PolicyContext;
import com.example.studentmanagement.model.ValidationResult;

public interface RegistrationPolicy {
    /**
     * Validate if a student can register for a course based on department policy
     * @param context The policy context containing student and course information
     * @return ValidationResult indicating whether registration is allowed
     */
    ValidationResult validate(PolicyContext context);

    /**
     * Get the department this policy applies to
     * @return Department name
     */
    String getDepartment();

    /**
     * Get a description of this policy
     * @return Policy description
     */
    String getDescription();
}
