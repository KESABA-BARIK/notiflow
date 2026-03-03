package com.notification.api.service;


import com.notification.api.entity.Notification;
import com.notification.api.repository.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationEventConsumer {
    private final NotificationRepository repository;
    public NotificationEventConsumer(NotificationRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "notifications", groupId = "notification-group")
    public void consume(Notification notification){
        System.out.println("Notification to: "+ notification.getRecipient());
        notification.setStatus("SENT");
        repository.save(notification);
    }
}
