package com.example.studentmanagement.service;

import com.example.studentmanagement.model.BillingResponse;

public interface BillingService {
    /**
     * Calculate billing for a student enrolling in a course
     * @param studentId The ID of the student
     * @param courseId The ID of the course
     * @return Detailed billing information
     */
    BillingResponse calculateBilling(Long studentId, Long courseId);
}
