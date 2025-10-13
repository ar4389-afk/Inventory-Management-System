const API_BASE_URL = '/api';

async function loadAlerts() {
    try {
        const response = await fetch(`${API_BASE_URL}/stock-alerts/unresolved`);
        const alerts = await response.json();
        displayAlerts(alerts);
    } catch (error) {
        console.error('Error loading alerts:', error);
    }
}

function displayAlerts(alerts) {
    const tbody = document.getElementById('alertsTable');
    if (alerts.length === 0) {
        tbody.innerHTML = '<tr><td colspan="6" class="text-center">No active alerts</td></tr>';
        return;
    }

    tbody.innerHTML = alerts.map(alert => `
        <tr>
            <td>${alert.product.name}</td>
            <td><span class="badge badge-warning">${alert.currentStock}</span></td>
            <td>${alert.minStockLevel}</td>
            <td>${new Date(alert.alertDate).toLocaleDateString()}</td>
            <td><span class="badge ${alert.resolved ? 'badge-success' : 'badge-danger'}">${alert.resolved ? 'Resolved' : 'Active'}</span></td>
            <td>
                <button class="btn btn-success" onclick="resolveAlert(${alert.id})">Resolve</button>
                <button class="btn btn-primary" onclick="createPurchaseOrder(${alert.product.id})">Order Stock</button>
            </td>
        </tr>
    `).join('');
}

async function resolveAlert(id) {
    if (!confirm('Mark this alert as resolved?')) return;

    try {
        const response = await fetch(`${API_BASE_URL}/stock-alerts/${id}/resolve`, {
            method: 'PUT'
        });

        if (response.ok) {
            alert('Alert resolved!');
            loadAlerts();
        } else {
            alert('Error resolving alert');
        }
    } catch (error) {
        console.error('Error resolving alert:', error);
    }
}

function createPurchaseOrder(productId) {
    alert('Purchase order creation for product ID: ' + productId + '\nRedirect to purchases page...');
    window.location.href = '/purchases.html';
}

document.addEventListener('DOMContentLoaded', loadAlerts);
