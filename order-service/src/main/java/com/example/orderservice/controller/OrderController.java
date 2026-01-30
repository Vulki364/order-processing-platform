package com.example.orderservice.controller;

import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.model.Order;
import com.example.orderservice.service.OrderSagaService;
import com.example.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderSagaService orderSagaService;


    public OrderController(OrderService orderService, OrderSagaService orderSagaService) {
        this.orderService = orderService;
        this.orderSagaService = orderSagaService;
    }

    @PostMapping
    public Order createOrder(@RequestBody @Valid CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping("/reserve")
    public ResponseEntity<String> reserveOrder(
            @RequestParam String orderId,
            @RequestParam String productId,
            @RequestParam int quantity) {

        orderSagaService.reserveStock(orderId, productId, quantity);
        return ResponseEntity.ok("Reservation request sent");
    }
}
