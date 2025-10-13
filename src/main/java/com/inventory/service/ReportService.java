package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.model.Sale;
import com.inventory.model.Purchase;
import com.inventory.repository.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private PurchaseRepository purchaseRepository;

    public byte[] generateInventoryReportExcel() throws IOException {
        List<Product> products = productRepository.findAll();

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Inventory Report");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"SKU", "Product Name", "Category", "Stock", "Cost Price", "Selling Price", "Status"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            int rowNum = 1;
            for (Product product : products) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(product.getSku());
                row.createCell(1).setCellValue(product.getName());
                row.createCell(2).setCellValue(product.getCategory().getName());
                row.createCell(3).setCellValue(product.getTotalStock());
                row.createCell(4).setCellValue(product.getCostPrice().doubleValue());
                row.createCell(5).setCellValue(product.getSellingPrice().doubleValue());
                row.createCell(6).setCellValue(product.getActive() ? "Active" : "Inactive");
            }

            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }

    public byte[] generateSalesReportExcel(LocalDateTime startDate, LocalDateTime endDate) throws IOException {
        List<Sale> sales = saleRepository.findBySaleDateBetween(startDate, endDate);

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sales Report");

            Row headerRow = sheet.createRow(0);
            String[] headers = {"Invoice No", "Customer", "Date", "Total Amount", "Discount", "Final Amount", "Payment Method"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            int rowNum = 1;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            for (Sale sale : sales) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(sale.getInvoiceNumber());
                row.createCell(1).setCellValue(sale.getCustomerName());
                row.createCell(2).setCellValue(sale.getSaleDate().format(formatter));
                row.createCell(3).setCellValue(sale.getTotalAmount().doubleValue());
                row.createCell(4).setCellValue(sale.getDiscount().doubleValue());
                row.createCell(5).setCellValue(sale.getFinalAmount().doubleValue());
                row.createCell(6).setCellValue(sale.getPaymentMethod().toString());
            }

            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }
}
