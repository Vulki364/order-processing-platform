package com.example.orderservice.service;


import com.example.orderservice.grpc.InventoryGrpcClient;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderSagaService {

    private final InventoryGrpcClient inventoryGrpcClient;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderSagaService(
            InventoryGrpcClient inventoryGrpcClient,
            KafkaTemplate<String, String> kafkaTemplate
    ) {
        this.inventoryGrpcClient = inventoryGrpcClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void reserveStock(String orderId, String productId, int quantity) {
        boolean success = inventoryGrpcClient.reserveProduct(productId, quantity);

        String message = orderId + ":" + productId + ":" + quantity;
        kafkaTemplate.send("order-reserve-topic", message);
        System.out.println("Sent message to Kafka: " + message);


        if (success) {
            kafkaTemplate.send("order.reserved", orderId);
        } else {
            kafkaTemplate.send("order.failed", orderId);
        }
    }
}
