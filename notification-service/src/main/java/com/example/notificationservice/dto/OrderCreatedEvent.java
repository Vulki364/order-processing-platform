package com.example.notificationservice.dto;

import java.time.Instant;

public class OrderCreatedEvent {

    private Long orderId;
    private String productId;
    private int quantity;
    private String status;
    private Instant createdAt;


    public Long getOrderId() {
        return orderId;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
