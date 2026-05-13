package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.FeeCalculationStrategy;

@Component
public class NormalFeeStrategy implements FeeCalculationStrategy {

    @Override
    public double calculateFee(Course course, Student student) {
        // Normal students pay full fee
        return course.getFee();
    }

    @Override
    public String getStrategyName() {
        return "NORMAL_FEE";
    }

    @Override
    public String getDescription() {
        return "Normal Student - Pays full course fee (100%)";
    }
}
