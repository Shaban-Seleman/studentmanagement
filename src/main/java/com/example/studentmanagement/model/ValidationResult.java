package com.example.studentmanagement.model;

public class ValidationResult {
    private boolean valid;
    private String message;
    private String policyApplied;

    public ValidationResult() {
    }

    public ValidationResult(boolean valid, String message, String policyApplied) {
        this.valid = valid;
        this.message = message;
        this.policyApplied = policyApplied;
    }

    public static ValidationResult success(String policyApplied) {
        return new ValidationResult(true, "Policy validation passed", policyApplied);
    }

    public static ValidationResult failure(String message, String policyApplied) {
        return new ValidationResult(false, message, policyApplied);
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPolicyApplied() {
        return policyApplied;
    }

    public void setPolicyApplied(String policyApplied) {
        this.policyApplied = policyApplied;
    }
}
