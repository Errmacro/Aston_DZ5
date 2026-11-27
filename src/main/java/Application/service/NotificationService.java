package Application.service;

import Application.events.EventType;
import Application.events.UserEvent;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private EmailSender emailSender;

    public NotificationService(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void processEvent(UserEvent event) {
        if (event.getType() == EventType.CREATE) {
            emailSender.sendEmail(event.getEmail(), "Уведомление","Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");
        } else if (event.getType() == EventType.DELETE) {
            emailSender.sendEmail(event.getEmail(), "Уведомление","Здравствуйте! Ваш аккаунт был успешно удален.");
        }
    }
}
