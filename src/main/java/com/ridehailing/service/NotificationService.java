package com.ridehailing.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    
    public void sendNotification(String userId, String message) {
        // Mock sending notification
        System.out.println("Notification sent to " + userId + ": " + message);
    }
}
