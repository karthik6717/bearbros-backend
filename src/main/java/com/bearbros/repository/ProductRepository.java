package com.bearbros.repository;

import com.bearbros.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByCategoryAndPriceBetween(String category, BigDecimal minPrice, BigDecimal maxPrice);
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    @Query("SELECT p FROM Product p WHERE p.name LIKE %:keyword% OR p.description LIKE %:keyword%")
    List<Product> searchProducts(@Param("keyword") String keyword);
    
    List<Product> findByStockGreaterThan(int stock);
    List<Product> findBySizesContaining(String size);
    List<Product> findByColorsContaining(String color);
    List<Product> findBySizesContainingAndColorsContaining(String size, String color);
    List<Product> findByCategoryAndSizesContainingAndColorsContainingAndPriceBetween(String category, String size, String color, BigDecimal minPrice, BigDecimal maxPrice);
}