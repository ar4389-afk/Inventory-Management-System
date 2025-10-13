const API_BASE_URL = '/api';

let categories = [];
let suppliers = [];

async function loadProducts() {
    try {
        const response = await fetch(`${API_BASE_URL}/products`);
        const products = await response.json();
        displayProducts(products);
    } catch (error) {
        console.error('Error loading products:', error);
    }
}

function displayProducts(products) {
    const tbody = document.getElementById('productsTable');
    if (products.length === 0) {
        tbody.innerHTML = '<tr><td colspan="8" class="text-center">No products found</td></tr>';
        return;
    }

    tbody.innerHTML = products.map(product => `
        <tr>
            <td>${product.sku}</td>
            <td>${product.name}</td>
            <td>${product.category.name}</td>
            <td>${product.totalStock}</td>
            <td>₹${product.costPrice.toLocaleString()}</td>
            <td>₹${product.sellingPrice.toLocaleString()}</td>
            <td><span class="badge ${product.active ? 'badge-success' : 'badge-danger'}">${product.active ? 'Active' : 'Inactive'}</span></td>
            <td>
                <button class="btn btn-primary" onclick="editProduct(${product.id})">Edit</button>
                <button class="btn btn-danger" onclick="deleteProduct(${product.id})">Delete</button>
            </td>
        </tr>
    `).join('');
}

async function loadLowStockProducts() {
    try {
        const response = await fetch(`${API_BASE_URL}/products/low-stock`);
        const products = await response.json();
        displayProducts(products);
    } catch (error) {
        console.error('Error loading low stock products:', error);
    }
}

async function loadCategories() {
    try {
        const response = await fetch(`${API_BASE_URL}/categories`);
        categories = await response.json();
        const select = document.getElementById('categoryId');
        select.innerHTML = '<option value="">Select Category</option>' +
            categories.map(cat => `<option value="${cat.id}">${cat.name}</option>`).join('');
    } catch (error) {
        console.error('Error loading categories:', error);
    }
}

async function loadSuppliers() {
    try {
        const response = await fetch(`${API_BASE_URL}/suppliers`);
        suppliers = await response.json();
        const select = document.getElementById('supplierId');
        select.innerHTML = '<option value="">Select Supplier</option>' +
            suppliers.map(sup => `<option value="${sup.id}">${sup.name}</option>`).join('');
    } catch (error) {
        console.error('Error loading suppliers:', error);
    }
}

function openAddProductModal() {
    document.getElementById('modalTitle').textContent = 'Add New Product';
    document.getElementById('productForm').reset();
    document.getElementById('productModal').classList.add('active');
}

function closeProductModal() {
    document.getElementById('productModal').classList.remove('active');
}

async function saveProduct(event) {
    event.preventDefault();
    
    const categoryId = document.getElementById('categoryId').value;
    const supplierId = document.getElementById('supplierId').value;

    const product = {
        sku: document.getElementById('sku').value,
        name: document.getElementById('productName').value,
        description: document.getElementById('description').value,
        category: categories.find(c => c.id == categoryId),
        costPrice: parseFloat(document.getElementById('costPrice').value),
        sellingPrice: parseFloat(document.getElementById('sellingPrice').value),
        minStockLevel: parseInt(document.getElementById('minStockLevel').value),
        unit: document.getElementById('unit').value,
        supplier: supplierId ? suppliers.find(s => s.id == supplierId) : null,
        active: true,
        totalStock: 0
    };

    try {
        const response = await fetch(`${API_BASE_URL}/products`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(product)
        });

        if (response.ok) {
            alert('Product added successfully!');
            closeProductModal();
            loadProducts();
        } else {
            alert('Error adding product');
        }
    } catch (error) {
        console.error('Error saving product:', error);
        alert('Error saving product');
    }
}

async function deleteProduct(id) {
    if (!confirm('Are you sure you want to delete this product?')) return;

    try {
        const response = await fetch(`${API_BASE_URL}/products/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            alert('Product deleted successfully!');
            loadProducts();
        } else {
            alert('Error deleting product');
        }
    } catch (error) {
        console.error('Error deleting product:', error);
    }
}

document.addEventListener('DOMContentLoaded', () => {
    loadProducts();
    loadCategories();
    loadSuppliers();
});
