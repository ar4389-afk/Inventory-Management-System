package com.inventory.service;

import com.inventory.model.*;
import com.inventory.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseStockRepository warehouseStockRepository;

    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }

    public Purchase getPurchaseById(Long id) {
        return purchaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Purchase not found"));
    }

    @Transactional
    public Purchase createPurchase(Purchase purchase) {
        purchase.setPurchaseOrderNumber("PO-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        purchase.setPurchaseDate(LocalDateTime.now());
        return purchaseRepository.save(purchase);
    }

    @Transactional
    public Purchase completePurchase(Long id) {
        Purchase purchase = getPurchaseById(id);
        if (purchase.getStatus() != Purchase.PurchaseStatus.PENDING) {
            throw new RuntimeException("Purchase is not in pending status");
        }

        for (PurchaseItem item : purchase.getItems()) {
            Product product = item.getProduct();
            product.setTotalStock(product.getTotalStock() + item.getQuantity());
            productRepository.save(product);

            WarehouseStock warehouseStock = warehouseStockRepository
                    .findByProductAndWarehouse(product, purchase.getWarehouse())
                    .orElse(new WarehouseStock());
            
            if (warehouseStock.getId() == null) {
                warehouseStock.setProduct(product);
                warehouseStock.setWarehouse(purchase.getWarehouse());
                warehouseStock.setQuantity(item.getQuantity());
            } else {
                warehouseStock.setQuantity(warehouseStock.getQuantity() + item.getQuantity());
            }
            warehouseStockRepository.save(warehouseStock);
        }

        purchase.setStatus(Purchase.PurchaseStatus.COMPLETED);
        return purchaseRepository.save(purchase);
    }

    public List<Purchase> getPurchasesByDateRange(LocalDateTime start, LocalDateTime end) {
        return purchaseRepository.findByPurchaseDateBetween(start, end);
    }
}
