const API_BASE_URL = '/api';

let stockChart, salesChart;

async function loadDashboardMetrics() {
    try {
        const response = await fetch(`${API_BASE_URL}/dashboard/metrics`);
        const data = await response.json();

        document.getElementById('totalProducts').textContent = data.totalProducts || 0;
        document.getElementById('totalStock').textContent = data.totalStock || 0;
        document.getElementById('lowStockCount').textContent = data.lowStockCount || 0;
        document.getElementById('monthlyRevenue').textContent = `₹${(data.monthlyRevenue || 0).toLocaleString()}`;

        loadLowStockTable(data.lowStockProducts || []);
        loadRecentSalesTable(data.recentSales || []);
        createStockChart(data);
        createSalesChart(data);
    } catch (error) {
        console.error('Error loading dashboard metrics:', error);
    }
}

function loadLowStockTable(products) {
    const tbody = document.getElementById('lowStockTable');
    if (products.length === 0) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-center">No low stock items</td></tr>';
        return;
    }

    tbody.innerHTML = products.map(product => `
        <tr>
            <td>${product.sku}</td>
            <td>${product.name}</td>
            <td>${product.totalStock}</td>
            <td>${product.minStockLevel}</td>
            <td><span class="badge badge-warning">Low Stock</span></td>
        </tr>
    `).join('');
}

function loadRecentSalesTable(sales) {
    const tbody = document.getElementById('recentSalesTable');
    if (sales.length === 0) {
        tbody.innerHTML = '<tr><td colspan="4" class="text-center">No recent sales</td></tr>';
        return;
    }

    tbody.innerHTML = sales.map(sale => `
        <tr>
            <td>${sale.invoiceNumber}</td>
            <td>${sale.customerName}</td>
            <td>₹${sale.finalAmount.toLocaleString()}</td>
            <td>${new Date(sale.saleDate).toLocaleDateString()}</td>
        </tr>
    `).join('');
}

function createStockChart(data) {
    const ctx = document.getElementById('stockChart');
    
    if (stockChart) {
        stockChart.destroy();
    }

    stockChart = new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: ['In Stock', 'Low Stock'],
            datasets: [{
                data: [
                    (data.totalProducts || 0) - (data.lowStockCount || 0),
                    data.lowStockCount || 0
                ],
                backgroundColor: ['#10b981', '#f59e0b'],
                borderWidth: 0
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    position: 'bottom'
                }
            }
        }
    });
}

function createSalesChart(data) {
    const ctx = document.getElementById('salesChart');
    
    if (salesChart) {
        salesChart.destroy();
    }

    const labels = ['Week 1', 'Week 2', 'Week 3', 'Week 4'];
    const salesData = [12, 19, 15, 25];

    salesChart = new Chart(ctx, {
        type: 'line',
        data: {
            labels: labels,
            datasets: [{
                label: 'Sales',
                data: salesData,
                borderColor: '#2563eb',
                backgroundColor: 'rgba(37, 99, 235, 0.1)',
                tension: 0.4,
                fill: true
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    display: false
                }
            },
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });
}

document.addEventListener('DOMContentLoaded', loadDashboardMetrics);
