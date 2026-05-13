package com.example.studentmanagement.service;

import com.example.studentmanagement.model.AuditLog;

public interface AuditService {
    /**
     * Log an audit entry to all available loggers
     * @param log The audit log entry to record
     */
    void logAction(AuditLog log);
}
