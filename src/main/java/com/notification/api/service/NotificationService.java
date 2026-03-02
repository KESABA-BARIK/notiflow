package com.notification.api.service;


import com.notification.api.entity.Notification;
import com.notification.api.repository.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification createNotification(String recipient, String subject, String message){
        Notification notification = new Notification(recipient,
                subject,
                message,
                "PENDING");

        return repository.save(notification);
    }
}
