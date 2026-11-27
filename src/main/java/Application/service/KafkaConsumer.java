package Application.service;

import Application.events.UserEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private NotificationService notificationService;

    public KafkaConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "user-notifications", groupId = "notification-service")
    public void listen(UserEvent event) {
        notificationService.processEvent(event);
    }
}
