package com.bearbros.controller;

import com.bearbros.model.WishlistItem;
import com.bearbros.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
    
    @Autowired
    private WishlistService wishlistService;

    @GetMapping
    public ResponseEntity<List<WishlistItem>> getUserWishlist(Authentication authentication) {
        String phoneNumber = authentication.getName();
        return ResponseEntity.ok(wishlistService.getUserWishlist(phoneNumber));
    }

    @PostMapping("/add")
    public ResponseEntity<WishlistItem> addToWishlist(
            Authentication authentication,
            @RequestParam Long productId) {
        String phoneNumber = authentication.getName();
        WishlistItem wishlistItem = wishlistService.addToWishlist(phoneNumber, productId);
        return ResponseEntity.ok(wishlistItem);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeFromWishlist(
            Authentication authentication,
            @RequestParam Long productId) {
        String phoneNumber = authentication.getName();
        wishlistService.removeFromWishlist(phoneNumber, productId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> isInWishlist(
            Authentication authentication,
            @RequestParam Long productId) {
        String phoneNumber = authentication.getName();
        boolean isInWishlist = wishlistService.isInWishlist(phoneNumber, productId);
        return ResponseEntity.ok(isInWishlist);
    }
} 