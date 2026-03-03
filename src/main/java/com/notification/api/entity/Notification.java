package com.notification.api.entity;


import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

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

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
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
    public String getStatus(){return status;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public long getId(){return id;}

    public void setId(long id){this.id = id;}
    public void setRecipient(String recipient){this.recipient = recipient;}
    public void setSubject(String subject){this.subject = subject;}
    public void setMessage(String message){this.message = message;}
    public void setStatus(String status){this.status = status;}
    public void setCreatedAt(LocalDateTime createdAt){this.createdAt = createdAt;}
}
