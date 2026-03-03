package com.notification.api.service;


import com.notification.api.entity.Notification;
import com.notification.api.repository.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationRepository repository;
    private final NotificationEventProducer producer;

    public NotificationService(NotificationRepository repository, NotificationEventProducer producer) {
        this.repository = repository;
        this.producer = producer;
    }

    public Notification createNotification(String recipient, String subject, String message){
        Notification notification = new Notification();
        notification.setRecipient(recipient);
        notification.setSubject(subject);
        notification.setMessage(message);
        notification.setStatus("PENDING");
        repository.save(notification);

        // Produce Kafka event
        producer.sendNotificationEvent(notification);

        return notification;
    }
}
