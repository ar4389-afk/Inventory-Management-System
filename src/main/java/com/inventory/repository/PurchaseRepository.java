package com.inventory.repository;

import com.inventory.model.Purchase;
import com.inventory.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findBySupplier(Supplier supplier);
    List<Purchase> findByPurchaseDateBetween(LocalDateTime start, LocalDateTime end);
}
