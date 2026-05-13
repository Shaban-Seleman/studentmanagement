package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.AuditLog;
import com.example.studentmanagement.service.AuditLogger;

@Component
public class ConsoleAuditLogger implements AuditLogger {

    @Override
    public void log(AuditLog log) {
        System.out.println("=== AUDIT LOG (CONSOLE) ===");
        System.out.println("Timestamp: " + log.getTimestamp());
        System.out.println("Action: " + log.getAction());
        System.out.println("Student ID: " + log.getStudentId());
        System.out.println("Course ID: " + log.getCourseId());
        System.out.println("Details: " + log.getDetails());
        System.out.println("Status: " + log.getStatus());
        System.out.println("===========================");
    }

    @Override
    public String getLoggerName() {
        return "CONSOLE";
    }

    @Override
    public boolean isAvailable() {
        return true; // Console is always available
    }
}
