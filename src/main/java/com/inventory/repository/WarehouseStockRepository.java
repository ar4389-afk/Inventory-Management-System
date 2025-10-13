package com.inventory.repository;

import com.inventory.model.WarehouseStock;
import com.inventory.model.Product;
import com.inventory.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WarehouseStockRepository extends JpaRepository<WarehouseStock, Long> {
    Optional<WarehouseStock> findByProductAndWarehouse(Product product, Warehouse warehouse);
    List<WarehouseStock> findByWarehouse(Warehouse warehouse);
    List<WarehouseStock> findByProduct(Product product);
}
