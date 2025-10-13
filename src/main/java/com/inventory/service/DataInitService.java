package com.inventory.service;

import com.inventory.model.*;
import com.inventory.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;

@Component
public class DataInitService implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFullName("System Administrator");
            admin.setEmail("admin@inventory.com");
            admin.setRole(User.UserRole.ADMIN);
            userRepository.save(admin);

            User manager = new User();
            manager.setUsername("manager");
            manager.setPassword(passwordEncoder.encode("manager123"));
            manager.setFullName("Warehouse Manager");
            manager.setEmail("manager@inventory.com");
            manager.setRole(User.UserRole.MANAGER);
            userRepository.save(manager);

            User staff = new User();
            staff.setUsername("staff");
            staff.setPassword(passwordEncoder.encode("staff123"));
            staff.setFullName("Staff Member");
            staff.setEmail("staff@inventory.com");
            staff.setRole(User.UserRole.STAFF);
            userRepository.save(staff);
        }

        if (categoryRepository.count() == 0) {
            Category electronics = new Category(null, "Electronics", "Electronic devices and accessories");
            Category furniture = new Category(null, "Furniture", "Office and home furniture");
            Category stationery = new Category(null, "Stationery", "Office supplies and stationery");
            categoryRepository.save(electronics);
            categoryRepository.save(furniture);
            categoryRepository.save(stationery);
        }

        if (supplierRepository.count() == 0) {
            Supplier supplier1 = new Supplier(null, "TechSupply Co.", "John Doe", "9876543210", "tech@supply.com", "123 Tech Street, City");
            Supplier supplier2 = new Supplier(null, "FurniWorld Ltd.", "Jane Smith", "9876543211", "info@furniworld.com", "456 Furniture Ave, City");
            supplierRepository.save(supplier1);
            supplierRepository.save(supplier2);
        }

        if (warehouseRepository.count() == 0) {
            Warehouse warehouse1 = new Warehouse(null, "Main Warehouse", "Downtown, Building A", "Michael Brown", "9876543220", true);
            Warehouse warehouse2 = new Warehouse(null, "Secondary Warehouse", "Industrial Area, Zone B", "Sarah Johnson", "9876543221", true);
            warehouseRepository.save(warehouse1);
            warehouseRepository.save(warehouse2);
        }

        if (productRepository.count() == 0) {
            Category electronics = categoryRepository.findAll().get(0);
            Supplier supplier = supplierRepository.findAll().get(0);

            Product product1 = new Product();
            product1.setSku("LAPTOP-001");
            product1.setName("Business Laptop");
            product1.setDescription("High-performance laptop for business use");
            product1.setCategory(electronics);
            product1.setCostPrice(new BigDecimal("45000"));
            product1.setSellingPrice(new BigDecimal("55000"));
            product1.setTotalStock(25);
            product1.setMinStockLevel(5);
            product1.setUnit("pcs");
            product1.setSupplier(supplier);
            productRepository.save(product1);

            Product product2 = new Product();
            product2.setSku("MOUSE-001");
            product2.setName("Wireless Mouse");
            product2.setDescription("Ergonomic wireless mouse");
            product2.setCategory(electronics);
            product2.setCostPrice(new BigDecimal("800"));
            product2.setSellingPrice(new BigDecimal("1200"));
            product2.setTotalStock(50);
            product2.setMinStockLevel(10);
            product2.setUnit("pcs");
            product2.setSupplier(supplier);
            productRepository.save(product2);
        }
    }
}
