package com.bearbros.controller;

import com.bearbros.dto.ProductRequest;
import com.bearbros.model.Product;
import com.bearbros.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getProductsByCategory(category));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        return ResponseEntity.ok(productService.searchProducts(keyword));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice) {
        
        if (category != null && minPrice != null && maxPrice != null) {
            return ResponseEntity.ok(productService.filterProductsByCategoryAndPrice(category, minPrice, maxPrice));
        } else if (minPrice != null && maxPrice != null) {
            return ResponseEntity.ok(productService.filterProductsByPrice(minPrice, maxPrice));
        } else if (category != null) {
            return ResponseEntity.ok(productService.getProductsByCategory(category));
        } else {
            return ResponseEntity.ok(productService.getAllProducts());
        }
    }

    @GetMapping("/available")
    public ResponseEntity<List<Product>> getAvailableProducts() {
        return ResponseEntity.ok(productService.getAvailableProducts());
    }

    @GetMapping("/filter/size")
    public ResponseEntity<List<Product>> filterBySize(@RequestParam String size) {
        return ResponseEntity.ok(productService.filterProductsBySize(size));
    }

    @GetMapping("/filter/color")
    public ResponseEntity<List<Product>> filterByColor(@RequestParam String color) {
        return ResponseEntity.ok(productService.filterProductsByColor(color));
    }

    @GetMapping("/filter/size-color")
    public ResponseEntity<List<Product>> filterBySizeAndColor(@RequestParam String size, @RequestParam String color) {
        return ResponseEntity.ok(productService.filterProductsBySizeAndColor(size, color));
    }

    @GetMapping("/filter/advanced")
    public ResponseEntity<List<Product>> filterByCategorySizeColorAndPrice(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String size,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice) {
        if (category != null && size != null && color != null && minPrice != null && maxPrice != null) {
            return ResponseEntity.ok(productService.filterProductsByCategorySizeColorAndPrice(category, size, color, minPrice, maxPrice));
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}