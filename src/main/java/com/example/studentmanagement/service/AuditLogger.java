package com.example.studentmanagement.service;

import com.example.studentmanagement.model.AuditLog;

public interface AuditLogger {
    /**
     * Log an audit entry
     * @param log The audit log entry to record
     */
    void log(AuditLog log);

    /**
     * Get the name/identifier of this logger
     * @return Logger name (e.g., "CONSOLE", "FILE", "DATABASE")
     */
    String getLoggerName();

    /**
     * Check if this logger is available/configured
     * @return true if the logger is ready to use
     */
    boolean isAvailable();
}
