package com.example.studentmanagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.model.AuditLog;
import com.example.studentmanagement.service.AuditLogger;
import com.example.studentmanagement.service.AuditService;

@Service
public class AuditServiceImpl implements AuditService {
    private final List<AuditLogger> auditLoggers;

    public AuditServiceImpl(List<AuditLogger> auditLoggers) {
        this.auditLoggers = auditLoggers;
    }

    @Override
    public void logAction(AuditLog log) {
        System.out.println("\n📝 Logging audit entry to " + auditLoggers.size() + " logger(s)...");

        for (AuditLogger logger : auditLoggers) {
            if (logger.isAvailable()) {
                try {
                    System.out.println("📤 Sending to " + logger.getLoggerName() + "...");
                    logger.log(log);
                    System.out.println("✅ " + logger.getLoggerName() + ": Logged successfully");
                } catch (Exception e) {
                    System.err.println("❌ " + logger.getLoggerName() + ": Failed - " + e.getMessage());
                    // Don't fail the operation if one logger fails
                }
            } else {
                System.out.println("⚠️  " + logger.getLoggerName() + " is not available, skipping...");
            }
        }

        System.out.println("📋 Audit logging complete.\n");
    }
}
