const API_BASE_URL = '/api';

async function loadWarehouses() {
    try {
        const response = await fetch(`${API_BASE_URL}/warehouses`);
        const warehouses = await response.json();
        displayWarehouses(warehouses);
    } catch (error) {
        console.error('Error loading warehouses:', error);
    }
}

function displayWarehouses(warehouses) {
    const tbody = document.getElementById('warehousesTable');
    if (warehouses.length === 0) {
        tbody.innerHTML = '<tr><td colspan="6" class="text-center">No warehouses found</td></tr>';
        return;
    }

    tbody.innerHTML = warehouses.map(warehouse => `
        <tr>
            <td>${warehouse.name}</td>
            <td>${warehouse.location}</td>
            <td>${warehouse.manager}</td>
            <td>${warehouse.phone || 'N/A'}</td>
            <td><span class="badge ${warehouse.active ? 'badge-success' : 'badge-danger'}">${warehouse.active ? 'Active' : 'Inactive'}</span></td>
            <td>
                <button class="btn btn-primary" onclick="viewStock(${warehouse.id})">View Stock</button>
            </td>
        </tr>
    `).join('');
}

function openAddWarehouseModal() {
    document.getElementById('warehouseForm').reset();
    document.getElementById('warehouseModal').classList.add('active');
}

function closeWarehouseModal() {
    document.getElementById('warehouseModal').classList.remove('active');
}

async function saveWarehouse(event) {
    event.preventDefault();

    const warehouse = {
        name: document.getElementById('warehouseName').value,
        location: document.getElementById('location').value,
        manager: document.getElementById('manager').value,
        phone: document.getElementById('phone').value,
        active: true
    };

    try {
        const response = await fetch(`${API_BASE_URL}/warehouses`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(warehouse)
        });

        if (response.ok) {
            alert('Warehouse added successfully!');
            closeWarehouseModal();
            loadWarehouses();
        } else {
            alert('Error adding warehouse');
        }
    } catch (error) {
        console.error('Error saving warehouse:', error);
    }
}

async function viewStock(warehouseId) {
    try {
        const response = await fetch(`${API_BASE_URL}/warehouses/${warehouseId}/stock`);
        const stock = await response.json();
        
        let stockInfo = 'Warehouse Stock:\n\n';
        stock.forEach(item => {
            stockInfo += `${item.product.name}: ${item.quantity} units\n`;
        });
        
        alert(stockInfo || 'No stock in this warehouse');
    } catch (error) {
        console.error('Error viewing stock:', error);
    }
}

document.addEventListener('DOMContentLoaded', loadWarehouses);
