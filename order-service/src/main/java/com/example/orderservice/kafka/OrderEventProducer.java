package com.example.orderservice.kafka;


import com.example.orderservice.event.OrderCreatedEvent;
import com.example.orderservice.model.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventProducer {

    private static final Logger logger = LoggerFactory.getLogger(OrderEventProducer.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;


    public OrderEventProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendOrderCreated(Order order) {
        try {
            OrderCreatedEvent event = new OrderCreatedEvent(
                    order.getId(),
                    order.getProductId(),
                    order.getQuantity(),
                    order.getStatus(),
                    order.getCreatedAt()
            );

            String json = objectMapper.writeValueAsString(event);

            kafkaTemplate.send("order.created", json);

            logger.info("OrderCreatedEvent sent: {}", json);

        } catch (Exception e) {
            logger.error("Failed to send OrderCreatedEvent", e);
        }
    }
}

