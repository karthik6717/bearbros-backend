package com.bearbros.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    @NotBlank(message = "Shipping address is required")
    private String shippingAddress;
    
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    
    private Long addressId;
    
    @NotEmpty(message = "Order items cannot be empty")
    private List<OrderItemRequest> orderItems;
    
    @Data
    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;
    }
} 