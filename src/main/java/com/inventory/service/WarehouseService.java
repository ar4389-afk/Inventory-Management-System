package com.inventory.service;

import com.inventory.model.Warehouse;
import com.inventory.model.WarehouseStock;
import com.inventory.model.Product;
import com.inventory.repository.WarehouseRepository;
import com.inventory.repository.WarehouseStockRepository;
import com.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private WarehouseStockRepository warehouseStockRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    public List<Warehouse> getActiveWarehouses() {
        return warehouseRepository.findByActiveTrue();
    }

    public Warehouse getWarehouseById(Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));
    }

    public Warehouse createWarehouse(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    public Warehouse updateWarehouse(Long id, Warehouse warehouseDetails) {
        Warehouse warehouse = getWarehouseById(id);
        warehouse.setName(warehouseDetails.getName());
        warehouse.setLocation(warehouseDetails.getLocation());
        warehouse.setManager(warehouseDetails.getManager());
        warehouse.setPhone(warehouseDetails.getPhone());
        warehouse.setActive(warehouseDetails.getActive());
        return warehouseRepository.save(warehouse);
    }

    public List<WarehouseStock> getWarehouseStock(Long warehouseId) {
        Warehouse warehouse = getWarehouseById(warehouseId);
        return warehouseStockRepository.findByWarehouse(warehouse);
    }

    @Transactional
    public void transferStock(Long productId, Long fromWarehouseId, Long toWarehouseId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        Warehouse fromWarehouse = getWarehouseById(fromWarehouseId);
        Warehouse toWarehouse = getWarehouseById(toWarehouseId);

        WarehouseStock fromStock = warehouseStockRepository
                .findByProductAndWarehouse(product, fromWarehouse)
                .orElseThrow(() -> new RuntimeException("Product not found in source warehouse"));

        if (fromStock.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock in source warehouse");
        }

        fromStock.setQuantity(fromStock.getQuantity() - quantity);
        warehouseStockRepository.save(fromStock);

        WarehouseStock toStock = warehouseStockRepository
                .findByProductAndWarehouse(product, toWarehouse)
                .orElse(new WarehouseStock());

        if (toStock.getId() == null) {
            toStock.setProduct(product);
            toStock.setWarehouse(toWarehouse);
            toStock.setQuantity(quantity);
        } else {
            toStock.setQuantity(toStock.getQuantity() + quantity);
        }
        warehouseStockRepository.save(toStock);
    }
}
