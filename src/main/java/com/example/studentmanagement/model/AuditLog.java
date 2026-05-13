package com.example.studentmanagement.model;

import java.time.LocalDateTime;

public class AuditLog {
    private LocalDateTime timestamp;
    private String action; // REGISTER or DROP
    private Long studentId;
    private Long courseId;
    private String details;
    private String status; // SUCCESS or FAILED

    public AuditLog() {
        this.timestamp = LocalDateTime.now();
    }

    public AuditLog(String action, Long studentId, Long courseId, String details, String status) {
        this.timestamp = LocalDateTime.now();
        this.action = action;
        this.studentId = studentId;
        this.courseId = courseId;
        this.details = details;
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
