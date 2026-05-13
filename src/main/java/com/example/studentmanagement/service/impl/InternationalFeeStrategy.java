package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.FeeCalculationStrategy;

@Component
public class InternationalFeeStrategy implements FeeCalculationStrategy {

    @Override
    public double calculateFee(Course course, Student student) {
        // International students pay 18% surcharge
        return course.getFee() * 1.18;
    }

    @Override
    public String getStrategyName() {
        return "INTERNATIONAL_SURCHARGE";
    }

    @Override
    public String getDescription() {
        return "International Student - Pays 18% surcharge on course fee";
    }
}
