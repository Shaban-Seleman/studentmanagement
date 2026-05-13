package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.AuditLog;
import com.example.studentmanagement.service.AuditLogger;

@Component
public class DatabaseAuditLogger implements AuditLogger {

    @Override
    public void log(AuditLog log) {
        // In a real implementation, this would save to database
        // For now, just simulate the operation
        System.out.println("[DatabaseAuditLogger] Would save to database: " + 
            log.getAction() + " for student " + log.getStudentId());
        
        // TODO: Implement actual database persistence
        // Example: auditRepository.save(log);
    }

    @Override
    public String getLoggerName() {
        return "DATABASE";
    }

    @Override
    public boolean isAvailable() {
        // In production, check database connection
        return true;
    }
}
