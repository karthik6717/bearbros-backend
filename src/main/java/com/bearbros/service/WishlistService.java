package com.bearbros.service;

import com.bearbros.model.Product;
import com.bearbros.model.User;
import com.bearbros.model.WishlistItem;
import com.bearbros.repository.ProductRepository;
import com.bearbros.repository.UserRepository;
import com.bearbros.repository.WishlistItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WishlistService {
    
    @Autowired
    private WishlistItemRepository wishlistItemRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProductRepository productRepository;

    public List<WishlistItem> getUserWishlist(String phoneNumber) {
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return wishlistItemRepository.findByUser(user);
    }

    public WishlistItem addToWishlist(String phoneNumber, Long productId) {
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Optional<WishlistItem> existingItem = wishlistItemRepository.findByUserAndProductId(user, productId);
        
        if (existingItem.isPresent()) {
            throw new RuntimeException("Product already in wishlist");
        }

        WishlistItem wishlistItem = new WishlistItem();
        wishlistItem.setUser(user);
        wishlistItem.setProduct(product);
        
        return wishlistItemRepository.save(wishlistItem);
    }

    public void removeFromWishlist(String phoneNumber, Long productId) {
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        wishlistItemRepository.deleteByUserAndProductId(user, productId);
    }

    public boolean isInWishlist(String phoneNumber, Long productId) {
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return wishlistItemRepository.findByUserAndProductId(user, productId).isPresent();
    }
} 