package com.example.studentmanagement.service.impl;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.AuditLog;
import com.example.studentmanagement.service.AuditLogger;

@Component
public class FileAuditLogger implements AuditLogger {
    private static final String LOG_FILE = "audit-log.txt";

    @Override
    public void log(AuditLog log) {
        try {
            // Ensure directory exists
            Path logPath = Paths.get(LOG_FILE);
            if (!Files.exists(logPath)) {
                Files.createFile(logPath);
            }

            // Append to file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
                writer.write("=== AUDIT LOG (FILE) ===");
                writer.newLine();
                writer.write("Timestamp: " + log.getTimestamp());
                writer.newLine();
                writer.write("Action: " + log.getAction());
                writer.newLine();
                writer.write("Student ID: " + log.getStudentId());
                writer.newLine();
                writer.write("Course ID: " + log.getCourseId());
                writer.newLine();
                writer.write("Details: " + log.getDetails());
                writer.newLine();
                writer.write("Status: " + log.getStatus());
                writer.newLine();
                writer.write("===========================");
                writer.newLine();
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Failed to write audit log to file: " + e.getMessage());
        }
    }

    @Override
    public String getLoggerName() {
        return "FILE";
    }

    @Override
    public boolean isAvailable() {
        return true; // File logger is always available
    }
}
