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

async function loadUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/users`);
        const users = await response.json();
        
        const tbody = document.getElementById('usersTable');
        tbody.innerHTML = users.map(user => `
            <tr>
                <td>${user.username}</td>
                <td>${user.fullName}</td>
                <td>${user.email}</td>
                <td><span class="badge badge-${user.role === 'ADMIN' ? 'danger' : 'success'}">${user.role}</span></td>
                <td><span class="badge ${user.active ? 'badge-success' : 'badge-danger'}">${user.active ? 'Active' : 'Inactive'}</span></td>
                <td>
                    ${!user.active ? `<button class="btn btn-success" onclick="activateUser(${user.id})">Activate</button>` : `<button class="btn btn-danger" onclick="deactivateUser(${user.id})">Deactivate</button>`}
                </td>
            </tr>
        `).join('');
    } catch (error) {
        console.error('Error loading users:', error);
        document.getElementById('usersTable').innerHTML = '<tr><td colspan="6" class="text-center">Admin access required</td></tr>';
    }
}

function openAddUserModal() {
    document.getElementById('userModal').classList.add('active');
}

function closeUserModal() {
    document.getElementById('userModal').classList.remove('active');
}

async function saveUser(event) {
    event.preventDefault();
    
    const user = {
        username: document.getElementById('username').value,
        password: document.getElementById('userPassword').value,
        fullName: document.getElementById('fullName').value,
        email: document.getElementById('userEmail').value,
        role: document.getElementById('userRole').value,
        active: true
    };

    try {
        const response = await fetch(`${API_BASE_URL}/users`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(user)
        });

        if (response.ok) {
            alert('User added!');
            closeUserModal();
            loadUsers();
        }
    } catch (error) {
        console.error('Error saving user:', error);
    }
}

async function deactivateUser(id) {
    if (!confirm('Deactivate this user?')) return;
    
    try {
        const response = await fetch(`${API_BASE_URL}/users/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            alert('User deactivated!');
            loadUsers();
        }
    } catch (error) {
        console.error('Error deactivating user:', error);
    }
}

async function activateUser(id) {
    try {
        const response = await fetch(`${API_BASE_URL}/users/${id}/activate`, {
            method: 'PUT'
        });

        if (response.ok) {
            alert('User activated!');
            loadUsers();
        }
    } catch (error) {
        console.error('Error activating user:', error);
    }
}

document.addEventListener('DOMContentLoaded', () => {
    loadCategories();
    loadSuppliers();
    loadUsers();
});
