# Inventory Management System

## Overview
A comprehensive, full-featured Inventory Management System built as a college project for APP (Application Programming Practices) subject. The application provides complete inventory control with modern UI/UX and enterprise-grade features.

## Tech Stack
- **Backend**: Java Spring Boot 3.2.0 (REST API)
- **Frontend**: HTML5, CSS3, JavaScript (ES6+) with Chart.js
- **Database**: PostgreSQL (Neon)
- **Security**: Spring Security with role-based access control
- **Build Tool**: Maven

## Architecture
- **Backend**: RESTful API following MVC pattern
  - Controllers: Handle HTTP requests
  - Services: Business logic layer
  - Repositories: Data access layer (Spring Data JPA)
  - Models: Entity classes with JPA annotations
- **Frontend**: Modern, responsive single-page application
- **Database**: Relational schema with proper relationships and constraints

## 8 Functional Modules

### 1. Dashboard
- Real-time key metrics (total products, stock levels, low inventory alerts)
- Visual analytics with Chart.js (doughnut and line charts)
- Recent sales tracking
- Monthly revenue display

### 2. Inventory Control
- Complete CRUD operations for products
- Category-based filtering
- SKU management
- Stock level monitoring
- Cost and selling price tracking
- Supplier assignment

### 3. Purchasing Module
- Purchase order creation and tracking
- Supplier management
- Automatic inventory updates on purchase completion
- Warehouse assignment for incoming stock
- Purchase history tracking

### 4. Sales & Order Management
- Customer order creation
- Invoice generation with unique invoice numbers
- Automatic stock deduction
- Multiple payment methods (Cash, Card, UPI, Net Banking)
- Discount application
- Multi-item sales support

### 5. Warehouse Management
- Multiple warehouse support
- Stock distribution across warehouses
- Inter-warehouse stock transfers
- Warehouse-specific stock tracking
- Location and manager assignment

### 6. Stock Replenishment
- Automated low stock alerts
- Minimum stock level configuration
- Stock alert resolution tracking
- Quick access to create purchase orders from alerts

### 7. Reporting & Analytics
- Inventory reports (Excel export)
- Sales reports with date range filtering (Excel export)
- Visual dashboard analytics
- Stock status overview

### 8. User Management & Security
- Role-based authentication (Admin, Manager, Staff)
- Secure password hashing with BCrypt
- Role-specific API access control:
  - **Admin**: Full access to all modules
  - **Manager**: Access to all operational modules (limited settings)
  - **Staff**: View and sales operations only
- Session management

## Default User Credentials
- **Admin**: username: `admin`, password: `admin123`
- **Manager**: username: `manager`, password: `manager123`
- **Staff**: username: `staff`, password: `staff123`

## Project Structure
```
├── pom.xml                           # Maven dependencies
├── src/main/
│   ├── java/com/inventory/
│   │   ├── InventoryManagementApplication.java
│   │   ├── config/
│   │   │   └── SecurityConfig.java   # Spring Security configuration
│   │   ├── model/                    # Entity classes
│   │   │   ├── User.java
│   │   │   ├── Product.java
│   │   │   ├── Category.java
│   │   │   ├── Supplier.java
│   │   │   ├── Warehouse.java
│   │   │   ├── Purchase.java
│   │   │   ├── Sale.java
│   │   │   ├── WarehouseStock.java
│   │   │   └── StockAlert.java
│   │   ├── repository/               # Data access layer
│   │   ├── service/                  # Business logic
│   │   │   ├── ProductService.java
│   │   │   ├── PurchaseService.java
│   │   │   ├── SaleService.java
│   │   │   ├── WarehouseService.java
│   │   │   ├── DashboardService.java
│   │   │   ├── ReportService.java
│   │   │   └── DataInitService.java
│   │   └── controller/               # REST API endpoints
│   └── resources/
│       ├── application.properties    # Configuration
│       └── static/                   # Frontend files
│           ├── index.html            # Dashboard
│           ├── login.html            # Login page
│           ├── products.html
│           ├── sales.html
│           ├── purchases.html
│           ├── warehouses.html
│           ├── stock-alerts.html
│           ├── reports.html
│           ├── settings.html
│           ├── css/style.css
│           └── js/                   # JavaScript modules
```

## Key Features
- **Modern UI/UX**: Clean, professional interface with responsive design
- **Real-time Updates**: Dynamic dashboard with live metrics
- **Data Visualization**: Interactive charts for better insights
- **Secure Authentication**: Password hashing and role-based access
- **Export Functionality**: Generate Excel reports for inventory and sales
- **Automatic Stock Management**: Seamless stock updates on purchases and sales
- **Alert System**: Low stock notifications and tracking
- **Multi-warehouse Support**: Manage inventory across multiple locations

## Database Schema
- **users**: User accounts with roles
- **categories**: Product categories
- **suppliers**: Supplier information
- **warehouses**: Warehouse locations
- **products**: Product catalog with pricing and stock
- **warehouse_stock**: Stock distribution by warehouse
- **purchases** & **purchase_items**: Purchase orders and line items
- **sales** & **sale_items**: Sales transactions and line items
- **stock_alerts**: Low stock notifications

## Running the Application
The application runs on port 5000 by default. Access it at the provided Replit URL.

## API Endpoints
All API endpoints require authentication based on user role:
- `/api/dashboard/**` - Dashboard metrics (All roles)
- `/api/products/**` - Product management (All roles)
- `/api/categories/**` - Category management (Admin, Manager)
- `/api/suppliers/**` - Supplier management (Admin, Manager)
- `/api/purchases/**` - Purchase operations (Admin, Manager)
- `/api/sales/**` - Sales operations (All roles)
- `/api/warehouses/**` - Warehouse management (Admin, Manager)
- `/api/stock-alerts/**` - Stock alerts (All roles)
- `/api/reports/**` - Report generation (Admin, Manager)

## Recent Changes
- 2025-10-13: Initial project setup with all 8 modules
- 2025-10-13: Implemented role-based security with Spring Security
- 2025-10-13: Added Excel export functionality for reports
- 2025-10-13: Created modern, responsive frontend with Chart.js

## Future Enhancements
- Barcode/QR code scanning for products
- Email notifications for low stock alerts
- Predictive analytics for stock forecasting
- Mobile app version
- Advanced reporting with PDF generation
- Audit logging for all transactions
