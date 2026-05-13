package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.FeeCalculationStrategy;

@Component
public class ScholarshipFeeStrategy implements FeeCalculationStrategy {

    @Override
    public double calculateFee(Course course, Student student) {
        // Scholarship students get 50% discount
        return course.getFee() * 0.5;
    }

    @Override
    public String getStrategyName() {
        return "SCHOLARSHIP_DISCOUNT";
    }

    @Override
    public String getDescription() {
        return "Scholarship Student - Gets 50% discount on course fee";
    }
}
