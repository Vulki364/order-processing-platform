package com.example.notificationservice.kafka;

import com.example.notificationservice.dto.OrderCreatedEvent;
import com.example.notificationservice.model.Notification;
import com.example.notificationservice.repository.NotificationRepository;
import com.example.notificationservice.service.NotificationService;
import org.springframework.data.mongodb.core.aggregation.BooleanOperators;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OrderEventListener {

    private final NotificationRepository notificationRepository;
    private final ObjectMapper objectMapper;

    public OrderEventListener(NotificationRepository notificationRepository, ObjectMapper objectMapper) {
        this.notificationRepository = notificationRepository;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "order.created", groupId = "notification-service")
    public void handleOrderCreated(String message) {
        System.out.println("Got: " + message);
        try {
            OrderCreatedEvent event =
                    objectMapper.readValue(message, OrderCreatedEvent.class);

            Notification notification = new Notification(
                    event.getOrderId().toString(),
                    "Order created. Product: " + event.getProductId()
                    + ", qty=" + event.getQuantity()
            );

            notificationRepository.save(notification);

            System.out.println("Notification saved for orderId: " + event.getOrderId());

        } catch (Exception e) {
            e.printStackTrace();
        }
}
}
