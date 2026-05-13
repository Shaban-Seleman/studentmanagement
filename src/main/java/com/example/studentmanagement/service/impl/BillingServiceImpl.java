package com.example.studentmanagement.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.model.BillingResponse;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.StudentType;
import com.example.studentmanagement.service.BillingService;
import com.example.studentmanagement.service.CourseService;
import com.example.studentmanagement.service.FeeCalculationStrategy;
import com.example.studentmanagement.service.StudentService;

@Service
public class BillingServiceImpl implements BillingService {
    private final StudentService studentService;
    private final CourseService courseService;
    private final Map<StudentType, FeeCalculationStrategy> strategyMap;

    public BillingServiceImpl(StudentService studentService, CourseService courseService, 
                             List<FeeCalculationStrategy> strategies) {
        this.studentService = studentService;
        this.courseService = courseService;
        
        // Create a map of StudentType to Strategy for easy lookup
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(
                    strategy -> getStudentTypeForStrategy(strategy),
                    strategy -> strategy
                ));
    }

    @Override
    public BillingResponse calculateBilling(Long studentId, Long courseId) {
        // Get student and course information
        Student student = studentService.getStudentById(studentId);
        if (student == null) {
            throw new IllegalArgumentException("Student not found with ID: " + studentId);
        }

        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found with ID: " + courseId);
        }

        // Determine the appropriate strategy based on student type
        StudentType studentType = student.getStudentType();
        FeeCalculationStrategy strategy = strategyMap.get(studentType);
        
        if (strategy == null) {
            // Default to normal fee strategy if type not found
            strategy = strategyMap.get(StudentType.NORMAL);
        }

        // Calculate fees
        double baseFee = course.getFee();
        double finalFee = strategy.calculateFee(course, student);
        
        // Calculate discount or surcharge amounts
        double discountAmount = 0.0;
        double surchargeAmount = 0.0;
        
        if (finalFee < baseFee) {
            // It's a discount
            discountAmount = baseFee - finalFee;
        } else if (finalFee > baseFee) {
            // It's a surcharge
            surchargeAmount = finalFee - baseFee;
        }

        // Build and return billing response
        return new BillingResponse(
            student.getStudentId(),
            student.getName(),
            student.getStudentType().toString(),
            course.getCourseId(),
            course.getTitle(),
            baseFee,
            strategy.getStrategyName(),
            discountAmount,
            surchargeAmount,
            finalFee
        );
    }

    /**
     * Helper method to map strategy to StudentType
     */
    private StudentType getStudentTypeForStrategy(FeeCalculationStrategy strategy) {
        String strategyName = strategy.getStrategyName();
        
        if (strategyName.contains("SCHOLARSHIP")) {
            return StudentType.SCHOLARSHIP;
        } else if (strategyName.contains("INTERNATIONAL")) {
            return StudentType.INTERNATIONAL;
        } else {
            return StudentType.NORMAL;
        }
    }
}
