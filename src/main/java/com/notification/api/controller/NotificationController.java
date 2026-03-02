package com.notification.api.controller;


import com.notification.api.entity.Notification;
import com.notification.api.service.NotificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }
    @PostMapping
    public Notification createNotification(@RequestBody Notification request) {
        return service.createNotification(
                request.getRecipient(),
                request.getSubject(),
                request.getMessage()
        );
    }
    @GetMapping("/test")
    public String test() {
        return "hello my nigga";
    }

}
