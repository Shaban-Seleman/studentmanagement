package com.example.studentmanagement.service.impl;

import org.springframework.stereotype.Component;

import com.example.studentmanagement.model.NotificationRequest;
import com.example.studentmanagement.model.NotificationResult;
import com.example.studentmanagement.service.NotificationProvider;

@Component
public class SmsNotificationProvider implements NotificationProvider {

    @Override
    public NotificationResult send(NotificationRequest request) {
        try {
            // Simulate SMS sending logic
            System.out.println("=== SMS NOTIFICATION ===");
            System.out.println("To: " + request.getRecipientContact());
            System.out.println("Message: " + request.getMessage());
            System.out.println("Transaction ID: " + request.getTransactionId());
            System.out.println("=========================");
            
            // In real implementation, integrate with SMS service (e.g., Twilio, AWS SNS)
            return new NotificationResult(
                getChannelName(),
                "SUCCESS",
                "SMS sent successfully to " + request.getRecipientContact()
            );
        } catch (Exception e) {
            return new NotificationResult(
                getChannelName(),
                "FAILED",
                "Failed to send SMS: " + e.getMessage()
            );
        }
    }

    @Override
    public String getChannelName() {
        return "SMS";
    }

    @Override
    public boolean isAvailable() {
        // Check if SMS configuration is available
        // For now, always return true
        return true;
    }
}
