package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.model.Sale;
import com.inventory.model.StockAlert;
import com.inventory.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private StockAlertRepository stockAlertRepository;

    public Map<String, Object> getDashboardMetrics() {
        Map<String, Object> metrics = new HashMap<>();

        List<Product> allProducts = productRepository.findAll();
        int totalStock = allProducts.stream()
                .mapToInt(Product::getTotalStock)
                .sum();

        List<Product> lowStockProducts = productRepository.findLowStockProducts();
        
        List<StockAlert> unresolvedAlerts = stockAlertRepository.findByResolvedFalse();

        LocalDateTime startOfMonth = LocalDateTime.now().withDayOfMonth(1).withHour(0).withMinute(0);
        List<Sale> monthlySales = saleRepository.findBySaleDateBetween(startOfMonth, LocalDateTime.now());
        
        BigDecimal monthlyRevenue = monthlySales.stream()
                .map(Sale::getFinalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<Sale> recentSales = saleRepository.findRecentSales();
        if (recentSales.size() > 10) {
            recentSales = recentSales.subList(0, 10);
        }

        metrics.put("totalProducts", allProducts.size());
        metrics.put("totalStock", totalStock);
        metrics.put("lowStockCount", lowStockProducts.size());
        metrics.put("lowStockProducts", lowStockProducts);
        metrics.put("alertsCount", unresolvedAlerts.size());
        metrics.put("monthlyRevenue", monthlyRevenue);
        metrics.put("monthlySalesCount", monthlySales.size());
        metrics.put("recentSales", recentSales);

        return metrics;
    }
}
