package com.example.studentmanagement.service;

import com.example.studentmanagement.model.NotificationRequest;
import com.example.studentmanagement.model.NotificationResult;

public interface NotificationProvider {
    /**
     * Send a notification through this channel
     * @param request The notification request containing recipient and message details
     * @return Result of the notification attempt
     */
    NotificationResult send(NotificationRequest request);

    /**
     * Get the name/identifier of this notification channel
     * @return Channel name (e.g., "EMAIL", "SMS", "WHATSAPP")
     */
    String getChannelName();

    /**
     * Check if this notification channel is available/configured
     * @return true if the channel is ready to send notifications
     */
    boolean isAvailable();
}
