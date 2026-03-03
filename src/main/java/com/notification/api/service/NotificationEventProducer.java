package com.notification.api.service;


import com.notification.api.entity.Notification;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationEventProducer {
    private final KafkaTemplate<String, Notification> kafkaTemplate;

    public NotificationEventProducer(KafkaTemplate<String, Notification> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendNotificationEvent(Notification notification){
        kafkaTemplate.send("notification", notification);
    }
}
