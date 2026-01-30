package com.example.orderservice.event;

import java.time.Instant;

public class OrderCreatedEvent {

    private Long orderId;
    private String productId;
    private Integer quantity;
    private String status;
    private Instant createdAt;

    public OrderCreatedEvent() {
    }

    public OrderCreatedEvent(Long orderId, String productId, Integer quantity, String status, Instant createdAt) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getProductId() {
        return productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
