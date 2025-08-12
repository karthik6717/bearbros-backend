package com.bearbros.service;

import com.bearbros.dto.ProductRequest;
import com.bearbros.model.Product;
import com.bearbros.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setImageFrontUrl(request.getImageFrontUrl());
        product.setImageBackUrl(request.getImageBackUrl());
        product.setImageSideUrl(request.getImageSideUrl());
        product.setCategory(request.getCategory());
        product.setStock(request.getStock());
        product.setSizes(request.getSizes());
        product.setColors(request.getColors());
        
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setImageFrontUrl(request.getImageFrontUrl());
        product.setImageBackUrl(request.getImageBackUrl());
        product.setImageSideUrl(request.getImageSideUrl());
        product.setCategory(request.getCategory());
        product.setStock(request.getStock());
        product.setSizes(request.getSizes());
        product.setColors(request.getColors());
        
        return productRepository.save(product);
    }

    public Product deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.deleteById(id);
        return product;
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }

    public List<Product> filterProductsByPrice(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    public List<Product> filterProductsByCategoryAndPrice(String category, BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByCategoryAndPriceBetween(category, minPrice, maxPrice);
    }

    public List<Product> getAvailableProducts() {
        return productRepository.findByStockGreaterThan(0);
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<Product> filterProductsBySize(String size) {
        return productRepository.findBySizesContaining(size);
    }

    public List<Product> filterProductsByColor(String color) {
        return productRepository.findByColorsContaining(color);
    }

    public List<Product> filterProductsBySizeAndColor(String size, String color) {
        return productRepository.findBySizesContainingAndColorsContaining(size, color);
    }

    public List<Product> filterProductsByCategorySizeColorAndPrice(String category, String size, String color, BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByCategoryAndSizesContainingAndColorsContainingAndPriceBetween(category, size, color, minPrice, maxPrice);
    }
}