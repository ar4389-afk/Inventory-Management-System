package com.inventory.controller;

import com.inventory.model.StockAlert;
import com.inventory.repository.StockAlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-alerts")
@CrossOrigin(origins = "*")
public class StockAlertController {

    @Autowired
    private StockAlertRepository stockAlertRepository;

    @GetMapping
    public ResponseEntity<List<StockAlert>> getAllAlerts() {
        return ResponseEntity.ok(stockAlertRepository.findAll());
    }

    @GetMapping("/unresolved")
    public ResponseEntity<List<StockAlert>> getUnresolvedAlerts() {
        return ResponseEntity.ok(stockAlertRepository.findByResolvedFalse());
    }

    @PutMapping("/{id}/resolve")
    public ResponseEntity<StockAlert> resolveAlert(@PathVariable Long id) {
        StockAlert alert = stockAlertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found"));
        alert.setResolved(true);
        return ResponseEntity.ok(stockAlertRepository.save(alert));
    }
}
