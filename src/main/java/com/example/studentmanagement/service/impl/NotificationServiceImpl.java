package com.example.studentmanagement.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.model.NotificationRequest;
import com.example.studentmanagement.model.NotificationResult;
import com.example.studentmanagement.service.NotificationProvider;
import com.example.studentmanagement.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {
    private final List<NotificationProvider> notificationProviders;

    // Spring will automatically inject all beans implementing NotificationProvider
    public NotificationServiceImpl(List<NotificationProvider> notificationProviders) {
        this.notificationProviders = notificationProviders;
    }

    @Override
    public List<NotificationResult> sendNotification(NotificationRequest request) {
        List<NotificationResult> results = new ArrayList<>();

        System.out.println("\n📢 Sending notifications through " + notificationProviders.size() + " channel(s)...");

        for (NotificationProvider provider : notificationProviders) {
            if (provider.isAvailable()) {
                System.out.println("📤 Sending via " + provider.getChannelName() + "...");
                NotificationResult result = provider.send(request);
                results.add(result);
                System.out.println("✅ " + provider.getChannelName() + ": " + result.getStatus());
            } else {
                System.out.println("⚠️  " + provider.getChannelName() + " is not available, skipping...");
            }
        }

        System.out.println("📬 Notification dispatch complete.\n");
        return results;
    }

    @Override
    public List<String> getAvailableChannels() {
        return notificationProviders.stream()
                .filter(NotificationProvider::isAvailable)
                .map(NotificationProvider::getChannelName)
                .collect(Collectors.toList());
    }
}
