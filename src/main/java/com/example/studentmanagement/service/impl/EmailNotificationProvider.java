package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.NotificationRequest;
import com.example.studentmanagement.model.NotificationResult;
import com.example.studentmanagement.service.NotificationProvider;

@Component
public class EmailNotificationProvider implements NotificationProvider {

    @Override
    public NotificationResult send(NotificationRequest request) {
        try {
            // Simulate email sending logic
            System.out.println("=== EMAIL NOTIFICATION ===");
            System.out.println("To: " + request.getRecipientContact());
            System.out.println("Subject: Course Registration Confirmation");
            System.out.println("Message: " + request.getMessage());
            System.out.println("Transaction ID: " + request.getTransactionId());
            System.out.println("=========================");
            
            // In real implementation, integrate with email service (e.g., JavaMail, SendGrid)
            return new NotificationResult(
                getChannelName(),
                "SUCCESS",
                "Email sent successfully to " + request.getRecipientContact()
            );
        } catch (Exception e) {
            return new NotificationResult(
                getChannelName(),
                "FAILED",
                "Failed to send email: " + e.getMessage()
            );
        }
    }

    @Override
    public String getChannelName() {
        return "EMAIL";
    }

    @Override
    public boolean isAvailable() {
        // Check if email configuration is available
        // For now, always return true
        return true;
    }
}
