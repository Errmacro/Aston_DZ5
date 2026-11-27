package Application.controller;

import Application.dto.EmailRequest;
import Application.service.EmailSender;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final EmailSender emailSender;

    public NotificationController(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @PostMapping
    public void sendNotification(@RequestBody EmailRequest request) {
        emailSender.sendEmail(request.getEmail(), request.getSubject(), request.getText());
    }
}
