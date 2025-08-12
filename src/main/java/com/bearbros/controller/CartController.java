package com.bearbros.controller;

import com.bearbros.model.CartItem;
import com.bearbros.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;

    @GetMapping
    public ResponseEntity<List<CartItem>> getUserCart(Authentication authentication) {
        String phoneNumber = authentication.getName();
        return ResponseEntity.ok(cartService.getUserCart(phoneNumber));
    }

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(
            Authentication authentication,
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") int quantity) {
        String phoneNumber = authentication.getName();
        CartItem cartItem = cartService.addToCart(phoneNumber, productId, quantity);
        return ResponseEntity.ok(cartItem);
    }

    @PutMapping("/update")
    public ResponseEntity<CartItem> updateCartItemQuantity(
            Authentication authentication,
            @RequestParam Long productId,
            @RequestParam int quantity) {
        String phoneNumber = authentication.getName();
        CartItem cartItem = cartService.updateCartItemQuantity(phoneNumber, productId, quantity);
        return ResponseEntity.ok(cartItem);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeFromCart(
            Authentication authentication,
            @RequestParam Long productId) {
        String phoneNumber = authentication.getName();
        cartService.removeFromCart(phoneNumber, productId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCart(Authentication authentication) {
        String phoneNumber = authentication.getName();
        cartService.clearCart(phoneNumber);
        return ResponseEntity.ok().build();
    }
}