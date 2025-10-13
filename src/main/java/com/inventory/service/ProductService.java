package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.model.Category;
import com.inventory.model.WarehouseStock;
import com.inventory.model.StockAlert;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.CategoryRepository;
import com.inventory.repository.WarehouseStockRepository;
import com.inventory.repository.StockAlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private WarehouseStockRepository warehouseStockRepository;

    @Autowired
    private StockAlertRepository stockAlertRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getProductsByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return productRepository.findByCategory(category);
    }

    public List<Product> getLowStockProducts() {
        return productRepository.findLowStockProducts();
    }

    @Transactional
    public Product createProduct(Product product) {
        if (productRepository.existsBySku(product.getSku())) {
            throw new RuntimeException("Product with this SKU already exists");
        }
        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setCategory(productDetails.getCategory());
        product.setCostPrice(productDetails.getCostPrice());
        product.setSellingPrice(productDetails.getSellingPrice());
        product.setMinStockLevel(productDetails.getMinStockLevel());
        product.setUnit(productDetails.getUnit());
        product.setSupplier(productDetails.getSupplier());
        product.setActive(productDetails.getActive());
        return productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.setActive(false);
        productRepository.save(product);
    }

    @Transactional
    public void checkAndCreateStockAlerts() {
        List<Product> lowStockProducts = getLowStockProducts();
        for (Product product : lowStockProducts) {
            StockAlert alert = new StockAlert();
            alert.setProduct(product);
            alert.setCurrentStock(product.getTotalStock());
            alert.setMinStockLevel(product.getMinStockLevel());
            alert.setResolved(false);
            stockAlertRepository.save(alert);
        }
    }
}
