package com.example.studentmanagement.model;

import java.time.LocalDateTime;

public class NotificationResult {
    private String channel;
    private String status; // SUCCESS or FAILED
    private LocalDateTime timestamp;
    private String message;

    public NotificationResult() {
        this.timestamp = LocalDateTime.now();
    }

    public NotificationResult(String channel, String status, String message) {
        this.channel = channel;
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
