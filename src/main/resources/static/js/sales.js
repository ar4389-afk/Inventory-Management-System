const API_BASE_URL = '/api';

let products = [];
let warehouses = [];

async function loadSales() {
    try {
        const response = await fetch(`${API_BASE_URL}/sales`);
        const sales = await response.json();
        displaySales(sales);
    } catch (error) {
        console.error('Error loading sales:', error);
    }
}

function displaySales(sales) {
    const tbody = document.getElementById('salesTable');
    if (sales.length === 0) {
        tbody.innerHTML = '<tr><td colspan="8" class="text-center">No sales found</td></tr>';
        return;
    }

    tbody.innerHTML = sales.map(sale => `
        <tr>
            <td>${sale.invoiceNumber}</td>
            <td>${sale.customerName}</td>
            <td>${new Date(sale.saleDate).toLocaleDateString()}</td>
            <td>₹${sale.totalAmount.toLocaleString()}</td>
            <td>₹${sale.discount.toLocaleString()}</td>
            <td><strong>₹${sale.finalAmount.toLocaleString()}</strong></td>
            <td><span class="badge badge-success">${sale.paymentMethod}</span></td>
            <td>
                <button class="btn btn-primary" onclick="viewSale(${sale.id})">View</button>
            </td>
        </tr>
    `).join('');
}

async function loadProducts() {
    try {
        const response = await fetch(`${API_BASE_URL}/products/active`);
        products = await response.json();
        updateProductSelects();
    } catch (error) {
        console.error('Error loading products:', error);
    }
}

async function loadWarehouses() {
    try {
        const response = await fetch(`${API_BASE_URL}/warehouses/active`);
        warehouses = await response.json();
        const select = document.getElementById('warehouseId');
        select.innerHTML = '<option value="">Select Warehouse</option>' +
            warehouses.map(w => `<option value="${w.id}">${w.name}</option>`).join('');
    } catch (error) {
        console.error('Error loading warehouses:', error);
    }
}

function updateProductSelects() {
    const selects = document.querySelectorAll('.productSelect');
    selects.forEach(select => {
        select.innerHTML = '<option value="">Select Product</option>' +
            products.map(p => `<option value="${p.id}">${p.name} (₹${p.sellingPrice})</option>`).join('');
    });
}

function openCreateSaleModal() {
    document.getElementById('saleForm').reset();
    document.getElementById('saleModal').classList.add('active');
}

function closeSaleModal() {
    document.getElementById('saleModal').classList.remove('active');
}

function addSaleItem() {
    const itemsContainer = document.getElementById('saleItems');
    const newItem = document.createElement('div');
    newItem.innerHTML = `
        <hr>
        <div class="form-group">
            <label>Product*</label>
            <select class="productSelect" required></select>
        </div>
        <div class="form-group">
            <label>Quantity*</label>
            <input type="number" class="quantityInput" value="1" min="1" required>
        </div>
    `;
    itemsContainer.appendChild(newItem);
    updateProductSelects();
}

async function saveSale(event) {
    event.preventDefault();

    const productSelects = document.querySelectorAll('.productSelect');
    const quantities = document.querySelectorAll('.quantityInput');

    const items = [];
    let totalAmount = 0;

    for (let i = 0; i < productSelects.length; i++) {
        const productId = productSelects[i].value;
        const quantity = parseInt(quantities[i].value);
        
        if (productId) {
            const product = products.find(p => p.id == productId);
            const itemTotal = product.sellingPrice * quantity;
            totalAmount += itemTotal;

            items.push({
                product: product,
                quantity: quantity,
                unitPrice: product.sellingPrice,
                totalPrice: itemTotal
            });
        }
    }

    const discount = parseFloat(document.getElementById('discount').value) || 0;
    const finalAmount = totalAmount - discount;

    const sale = {
        customerName: document.getElementById('customerName').value,
        customerPhone: document.getElementById('customerPhone').value,
        customerEmail: document.getElementById('customerEmail').value,
        warehouse: warehouses.find(w => w.id == document.getElementById('warehouseId').value),
        totalAmount: totalAmount,
        discount: discount,
        finalAmount: finalAmount,
        paymentMethod: document.getElementById('paymentMethod').value,
        items: items
    };

    try {
        const response = await fetch(`${API_BASE_URL}/sales`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(sale)
        });

        if (response.ok) {
            alert('Sale created successfully!');
            closeSaleModal();
            loadSales();
        } else {
            const error = await response.text();
            alert('Error creating sale: ' + error);
        }
    } catch (error) {
        console.error('Error saving sale:', error);
        alert('Error saving sale');
    }
}

async function viewSale(id) {
    try {
        const response = await fetch(`${API_BASE_URL}/sales/${id}`);
        const sale = await response.json();
        alert(`Invoice: ${sale.invoiceNumber}\nCustomer: ${sale.customerName}\nTotal: ₹${sale.finalAmount}`);
    } catch (error) {
        console.error('Error viewing sale:', error);
    }
}

document.addEventListener('DOMContentLoaded', () => {
    loadSales();
    loadProducts();
    loadWarehouses();
});
