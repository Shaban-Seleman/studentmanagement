package com.example.studentmanagement.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.model.Department;
import com.example.studentmanagement.model.PolicyContext;
import com.example.studentmanagement.model.ValidationResult;
import com.example.studentmanagement.service.PolicyEngine;
import com.example.studentmanagement.service.RegistrationPolicy;

@Service
public class PolicyEngineImpl implements PolicyEngine {
    private final Map<String, RegistrationPolicy> policyMap;

    public PolicyEngineImpl(List<RegistrationPolicy> policies) {
        // Create a map of department name to policy for easy lookup
        this.policyMap = policies.stream()
                .collect(Collectors.toMap(
                    RegistrationPolicy::getDepartment,
                    policy -> policy
                ));
    }

    @Override
    public ValidationResult validateRegistration(PolicyContext context) {
        // Get the department from the course
        Department department = context.getCourse().getDepartment();
        
        if (department == null) {
            // Default to success if no department is set
            return ValidationResult.success("NO_POLICY");
        }

        // Find the appropriate policy for this department
        RegistrationPolicy policy = policyMap.get(department.name());
        
        if (policy == null) {
            // No policy found for this department, allow registration
            return ValidationResult.success("NO_POLICY_FOR_" + department.name());
        }

        // Validate using the department-specific policy
        return policy.validate(context);
    }
}
