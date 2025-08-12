package com.bearbros.config;

import com.bearbros.model.Product;
import com.bearbros.model.User;
import com.bearbros.repository.ProductRepository;
import com.bearbros.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create admin user if not exists
        if (!userRepository.existsByPhoneNumber("1234567890")) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setPhoneNumber("1234567890");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            userRepository.save(admin);
        }

        // Create sample products if none exist
        if (productRepository.count() == 0) {
            Product product1 = new Product();
            product1.setName("Classic White T-Shirt");
            product1.setDescription("Comfortable cotton t-shirt perfect for everyday wear");
            product1.setPrice(new BigDecimal("29.99"));
            product1.setCategory("T-Shirts");
            product1.setStock(50);
            product1.setImageFrontUrl("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400");
            product1.setImageBackUrl("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400");
            product1.setImageSideUrl("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400");

            Product product2 = new Product();
            product2.setName("Denim Jeans");
            product2.setDescription("High-quality denim jeans with perfect fit");
            product2.setPrice(new BigDecimal("79.99"));
            product2.setCategory("Jeans");
            product2.setStock(30);
            product2.setImageFrontUrl("https://images.unsplash.com/photo-1542272604-787c3835535d?w=400");
            product2.setImageBackUrl("https://images.unsplash.com/photo-1542272604-787c3835535d?w=400");
            product2.setImageSideUrl("https://images.unsplash.com/photo-1542272604-787c3835535d?w=400");

            Product product3 = new Product();
            product3.setName("Casual Hoodie");
            product3.setDescription("Warm and comfortable hoodie for cold weather");
            product3.setPrice(new BigDecimal("59.99"));
            product3.setCategory("Hoodies");
            product3.setStock(25);
            product3.setImageFrontUrl("https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=400");
            product3.setImageBackUrl("https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=400");
            product3.setImageSideUrl("https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=400");

            Product product4 = new Product();
            product4.setName("Formal Shirt");
            product4.setDescription("Elegant formal shirt for professional settings");
            product4.setPrice(new BigDecimal("89.99"));
            product4.setCategory("Shirts");
            product4.setStock(20);
            product4.setImageFrontUrl("https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=400");
            product4.setImageBackUrl("https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=400");
            product4.setImageSideUrl("https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=400");

            Product product5 = new Product();
            product5.setName("Sneakers");
            product5.setDescription("Comfortable sneakers for daily use");
            product5.setPrice(new BigDecimal("129.99"));
            product5.setCategory("Shoes");
            product5.setStock(15);
            product5.setImageFrontUrl("https://images.unsplash.com/photo-1549298916-b41d501d3772?w=400");
            product5.setImageBackUrl("https://images.unsplash.com/photo-1549298916-b41d501d3772?w=400");
            product5.setImageSideUrl("https://images.unsplash.com/photo-1549298916-b41d501d3772?w=400");

            productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5));
        }
    }
} 