const API_BASE_URL = '/api';

async function loadCategories() {
    try {
        const response = await fetch(`${API_BASE_URL}/categories`);
        const categories = await response.json();
        
        const tbody = document.getElementById('categoriesTable');
        tbody.innerHTML = categories.map(cat => `
            <tr>
                <td>${cat.name}</td>
                <td>${cat.description || 'N/A'}</td>
            </tr>
        `).join('');
    } catch (error) {
        console.error('Error loading categories:', error);
    }
}

async function loadSuppliers() {
    try {
        const response = await fetch(`${API_BASE_URL}/suppliers`);
        const suppliers = await response.json();
        
        const tbody = document.getElementById('suppliersTable');
        tbody.innerHTML = suppliers.map(sup => `
            <tr>
                <td>${sup.name}</td>
                <td>${sup.contactPerson}</td>
                <td>${sup.phone}</td>
                <td>${sup.email || 'N/A'}</td>
            </tr>
        `).join('');
    } catch (error) {
        console.error('Error loading suppliers:', error);
    }
}

function openAddCategoryModal() {
    document.getElementById('categoryModal').classList.add('active');
}

function closeCategoryModal() {
    document.getElementById('categoryModal').classList.remove('active');
}

function openAddSupplierModal() {
    document.getElementById('supplierModal').classList.add('active');
}

function closeSupplierModal() {
    document.getElementById('supplierModal').classList.remove('active');
}

async function saveCategory(event) {
    event.preventDefault();
    
    const category = {
        name: document.getElementById('categoryName').value,
        description: document.getElementById('categoryDesc').value
    };

    try {
        const response = await fetch(`${API_BASE_URL}/categories`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(category)
        });

        if (response.ok) {
            alert('Category added!');
            closeCategoryModal();
            loadCategories();
        }
    } catch (error) {
        console.error('Error saving category:', error);
    }
}

async function saveSupplier(event) {
    event.preventDefault();
    
    const supplier = {
        name: document.getElementById('supplierName').value,
        contactPerson: document.getElementById('contactPerson').value,
        phone: document.getElementById('supplierPhone').value,
        email: document.getElementById('supplierEmail').value,
        address: document.getElementById('supplierAddress').value
    };

    try {
        const response = await fetch(`${API_BASE_URL}/suppliers`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(supplier)
        });

        if (response.ok) {
            alert('Supplier added!');
            closeSupplierModal();
            loadSuppliers();
        }
    } catch (error) {
        console.error('Error saving supplier:', error);
    }
}

document.addEventListener('DOMContentLoaded', () => {
    loadCategories();
    loadSuppliers();
});
