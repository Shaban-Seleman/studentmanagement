package com.example.studentmanagement.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.model.RegistrationResponse;
import com.example.studentmanagement.service.StudentService;

@RestController
public class RegistrationController {
    private final StudentService studentService;

    public RegistrationController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/registrations")
    public RegistrationResponse registerForCourse(@RequestBody Map<String, Long> request) {
        Long studentId = request.get("studentId");
        Long courseId = request.get("courseId");

        String result = studentService.registerForCourse(studentId, courseId);

        RegistrationResponse response = new RegistrationResponse();
        
        if (result.startsWith("SUCCESS:")) {
            String transactionId = result.substring(8); // Remove "SUCCESS:" prefix
            response.setStatus("SUCCESS");
            response.setTransactionId(transactionId);
            response.setMessage("Registration completed");
        } else {
            // Handle different error formats
            if (result.startsWith("ERROR:POLICY_VIOLATION:")) {
                // Policy violation errors include the message after the prefix
                String errorMessage = result.substring(23); // Remove "ERROR:POLICY_VIOLATION:" prefix
                response.setStatus("FAILED");
                response.setTransactionId(null);
                response.setMessage(errorMessage);
            } else {
                // Extract error code
                String errorCode = result.substring(6); // Remove "ERROR:" prefix
                response.setStatus("FAILED");
                response.setTransactionId(null);
                
                // Set appropriate error message
                switch (errorCode) {
                    case "STUDENT_NOT_FOUND":
                        response.setMessage("Student not found");
                        break;
                    case "COURSE_NOT_FOUND":
                        response.setMessage("Course not found");
                        break;
                    case "COURSE_FULL":
                        response.setMessage("Course is full");
                        break;
                    case "ALREADY_REGISTERED":
                        response.setMessage("Already registered for this course");
                        break;
                    case "MAX_COURSES_REACHED":
                        response.setMessage("Maximum course limit reached (5 courses)");
                        break;
                    default:
                        response.setMessage("Registration failed");
                        break;
                }
            }
        }

        return response;
    }

    @PostMapping("/registrations/drop")
    public RegistrationResponse dropCourse(@RequestBody Map<String, Long> request) {
        Long studentId = request.get("studentId");
        Long courseId = request.get("courseId");

        String result = studentService.dropCourse(studentId, courseId);

        RegistrationResponse response = new RegistrationResponse();
        
        if (result.startsWith("SUCCESS:")) {
            response.setStatus("SUCCESS");
            response.setTransactionId(null);
            response.setMessage(result.substring(8)); // Remove "SUCCESS:" prefix
        } else {
            // Extract error code
            String errorCode = result.substring(6); // Remove "ERROR:" prefix
            response.setStatus("FAILED");
            response.setTransactionId(null);
            
            // Set appropriate error message
            switch (errorCode) {
                case "STUDENT_NOT_FOUND":
                    response.setMessage("Student not found");
                    break;
                case "COURSE_NOT_FOUND":
                    response.setMessage("Course not found");
                    break;
                case "NOT_ENROLLED":
                    response.setMessage("Student is not enrolled in this course");
                    break;
                default:
                    response.setMessage("Drop course failed");
                    break;
            }
        }

        return response;
    }
}
