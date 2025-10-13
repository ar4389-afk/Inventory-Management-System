package com.inventory.repository;

import com.inventory.model.Product;
import com.inventory.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsBySku(String sku);
    List<Product> findByCategory(Category category);
    List<Product> findByActiveTrue();
    
    @Query("SELECT p FROM Product p WHERE p.totalStock <= p.minStockLevel")
    List<Product> findLowStockProducts();
}
