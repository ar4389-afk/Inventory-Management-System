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
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseStockRepository warehouseStockRepository;

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Sale getSaleById(Long id) {
        return saleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sale not found"));
    }

    @Transactional
    public Sale createSale(Sale sale) {
        sale.setInvoiceNumber("INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        sale.setSaleDate(LocalDateTime.now());

        for (SaleItem item : sale.getItems()) {
            Product product = item.getProduct();
            
            if (product.getTotalStock() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            product.setTotalStock(product.getTotalStock() - item.getQuantity());
            productRepository.save(product);

            WarehouseStock warehouseStock = warehouseStockRepository
                    .findByProductAndWarehouse(product, sale.getWarehouse())
                    .orElseThrow(() -> new RuntimeException("Product not available in this warehouse"));

            if (warehouseStock.getQuantity() < item.getQuantity()) {
                throw new RuntimeException("Insufficient warehouse stock for: " + product.getName());
            }

            warehouseStock.setQuantity(warehouseStock.getQuantity() - item.getQuantity());
            warehouseStockRepository.save(warehouseStock);
        }

        return saleRepository.save(sale);
    }

    public List<Sale> getSalesByDateRange(LocalDateTime start, LocalDateTime end) {
        return saleRepository.findBySaleDateBetween(start, end);
    }

    public List<Sale> getRecentSales() {
        return saleRepository.findRecentSales();
    }
}
