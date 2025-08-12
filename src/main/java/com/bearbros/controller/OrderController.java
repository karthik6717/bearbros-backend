package com.bearbros.controller;

import com.bearbros.dto.OrderRequest;
import com.bearbros.model.Order;
import com.bearbros.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(
            Authentication authentication,
            @Valid @RequestBody OrderRequest request) {
        String phoneNumber = authentication.getName();
        Order order = orderService.createOrder(phoneNumber, request);
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getUserOrders(Authentication authentication) {
        String phoneNumber = authentication.getName();
        return ResponseEntity.ok(orderService.getUserOrders(phoneNumber));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(
            Authentication authentication,
            @PathVariable Long id) {
        String phoneNumber = authentication.getName();
        Order order = orderService.getOrderById(id);
        
        // Ensure user can only access their own orders
        if (!order.getUser().getPhoneNumber().equals(phoneNumber)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        return ResponseEntity.ok(order);
    }
} 