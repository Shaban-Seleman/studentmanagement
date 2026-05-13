package com.example.studentmanagement.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.model.NotificationRequest;
import com.example.studentmanagement.model.NotificationResult;
import com.example.studentmanagement.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Get list of all available notification channels
     */
    @GetMapping("/channels")
    public Map<String, Object> getAvailableChannels() {
        List<String> channels = notificationService.getAvailableChannels();
        
        Map<String, Object> response = new HashMap<>();
        response.put("availableChannels", channels);
        response.put("count", channels.size());
        
        return response;
    }

    /**
     * Send a test notification
     */
    @PostMapping("/test")
    public Map<String, Object> sendTestNotification(@RequestBody NotificationRequest request) {
        List<NotificationResult> results = notificationService.sendNotification(request);
        
        Map<String, Object> response = new HashMap<>();
        response.put("results", results);
        response.put("totalChannels", results.size());
        response.put("successfulSends", results.stream().filter(r -> "SUCCESS".equals(r.getStatus())).count());
        response.put("failedSends", results.stream().filter(r -> "FAILED".equals(r.getStatus())).count());
        
        return response;
    }
}
