package com.inventory.controller;

import com.inventory.model.Warehouse;
import com.inventory.model.WarehouseStock;
import com.inventory.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/warehouses")
@CrossOrigin(origins = "*")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.getAllWarehouses());
    }

    @GetMapping("/active")
    public ResponseEntity<List<Warehouse>> getActiveWarehouses() {
        return ResponseEntity.ok(warehouseService.getActiveWarehouses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id) {
        return ResponseEntity.ok(warehouseService.getWarehouseById(id));
    }

    @GetMapping("/{id}/stock")
    public ResponseEntity<List<WarehouseStock>> getWarehouseStock(@PathVariable Long id) {
        return ResponseEntity.ok(warehouseService.getWarehouseStock(id));
    }

    @PostMapping
    public ResponseEntity<Warehouse> createWarehouse(@RequestBody Warehouse warehouse) {
        return ResponseEntity.ok(warehouseService.createWarehouse(warehouse));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Long id, @RequestBody Warehouse warehouse) {
        return ResponseEntity.ok(warehouseService.updateWarehouse(id, warehouse));
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transferStock(@RequestBody Map<String, Object> transferData) {
        Long productId = Long.valueOf(transferData.get("productId").toString());
        Long fromWarehouseId = Long.valueOf(transferData.get("fromWarehouseId").toString());
        Long toWarehouseId = Long.valueOf(transferData.get("toWarehouseId").toString());
        Integer quantity = Integer.valueOf(transferData.get("quantity").toString());
        
        warehouseService.transferStock(productId, fromWarehouseId, toWarehouseId, quantity);
        return ResponseEntity.ok("Stock transferred successfully");
    }
}
