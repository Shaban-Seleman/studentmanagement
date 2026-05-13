package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;

public interface FeeCalculationStrategy {
    /**
     * Calculate the fee for a student enrolling in a course
     * @param course The course being enrolled
     * @param student The student enrolling
     * @return The calculated fee amount
     */
    double calculateFee(Course course, Student student);

    /**
     * Get the name/identifier of this billing strategy
     * @return Strategy name (e.g., "NORMAL_FEE", "SCHOLARSHIP_DISCOUNT")
     */
    String getStrategyName();

    /**
     * Get a human-readable description of this strategy
     * @return Strategy description
     */
    String getDescription();
}
