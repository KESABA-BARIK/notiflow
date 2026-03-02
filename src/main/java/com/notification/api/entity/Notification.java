package com.notification.api.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String recipient;

    private String subject;

    @Column(length = 2000)
    private String message;

    private String status; // PENDING, SENT, FAILED

    private LocalDateTime createdAt;

    public Notification() {}

    public Notification(String recipient, String subject, String message, String status) {
        this.recipient = recipient;
        this.subject = subject;
        this.message = message;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    public String getRecipient(){return recipient;}
    public String getSubject(){return subject;}
    public String getMessage(){return message;}
}
