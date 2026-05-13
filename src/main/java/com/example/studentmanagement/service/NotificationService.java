package com.example.studentmanagement.service;

import java.util.List;

import com.example.studentmanagement.model.NotificationRequest;
import com.example.studentmanagement.model.NotificationResult;

public interface NotificationService {
    /**
     * Send notification through all available channels
     * @param request The notification request
     * @return List of results from each channel
     */
    List<NotificationResult> sendNotification(NotificationRequest request);

    /**
     * Get list of all available notification channels
     * @return List of channel names
     */
    List<String> getAvailableChannels();
}
