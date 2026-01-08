// ===== CHECK AUTH ON LOAD =====
document.addEventListener('DOMContentLoaded', function () {
    const user = checkAuth();
    if (user) {
        // Update user display
        const userNameEl = document.getElementById('userName');
        const userRoleEl = document.querySelector('.user-role');
        if (userNameEl) userNameEl.textContent = user.username || 'User';
        if (userRoleEl) userRoleEl.textContent = user.role || 'Role';

        // Initialize role-specific dashboard
        initializeDashboard(user.role);
    }
});

// ===== INITIALIZE DASHBOARD =====
function initializeDashboard(role) {
    // Load common data
    loadMetricsData(role);
    loadTables();

    // Add role-specific quick actions
    addQuickActions(role);

    // Update page title based on role
    const pageTitle = document.querySelector('.page-title');
    if (pageTitle) {
        if (role === 'STAFF') pageTitle.textContent = 'Dashboard Staff';
        else if (role === 'DOCTOR') pageTitle.textContent = 'Dashboard Dokter';
        else pageTitle.textContent = 'Dashboard Admin';
    }
}

// ===== ADD QUICK ACTIONS =====
function addQuickActions(role) {
    const breadcrumb = document.querySelector('.breadcrumb');
    if (!breadcrumb) return;

    let quickActionsHTML = '<div class="quick-actions" style="margin: 20px 0; display: flex; gap: 10px; flex-wrap: wrap;">';

    if (role === 'STAFF') {
        quickActionsHTML += `
            <a href="antrian.html" class="btn btn-primary"><i class="fas fa-clipboard-list"></i> Kelola Antrian</a>
            <a href="pasien.html" class="btn btn-secondary"><i class="fas fa-user-plus"></i> Daftar Pasien Baru</a>
        `;
    } else if (role === 'DOCTOR') {
        quickActionsHTML += `
            <a href="pemeriksaan.html" class="btn btn-primary"><i class="fas fa-stethoscope"></i> Mulai Pemeriksaan</a>
            <a href="resep.html" class="btn btn-secondary"><i class="fas fa-file-prescription"></i> Buat Resep</a>
        `;
    } else {
        // Admin
        quickActionsHTML += `
            <a href="laporan.html" class="btn btn-primary"><i class="fas fa-chart-bar"></i> Lihat Laporan</a>
            <a href="pengguna.html" class="btn btn-secondary"><i class="fas fa-user-cog"></i> Kelola User</a>
        `;
    }

    quickActionsHTML += '</div>';
    breadcrumb.insertAdjacentHTML('afterend', quickActionsHTML);
}

// ===== LOAD METRICS DATA =====
async function loadMetricsData(role) {
    try {
        // Fetch data from existing APIs
        const [patients, doctors, todayAppointments, medicines] = await Promise.all([
            fetchAPI('/pasien'),
            fetchAPI('/dokter'),
            fetchAPI('/janji-temu/today'),
            fetchAPI('/obat')
        ]);

        // Calculate metrics
        const totalPatients = patients.length;
        const totalDoctors = doctors.length;
        const todayCount = todayAppointments.length;
        const lowStockMedicines = medicines.filter(m => m.stock < 50).length;
        const inQueueCount = todayAppointments.filter(a => a.status === 'ANTRI').length;
        const terdaftarCount = todayAppointments.filter(a => a.status === 'TERDAFTAR').length;
        const selesaiCount = todayAppointments.filter(a => a.status === 'SELESAI').length;

        // Get metric elements
        const metricCards = document.querySelectorAll('.metric-card');
        const metricValues = document.querySelectorAll('.metric-card .metric-content h3');
        const metricLabels = document.querySelectorAll('.metric-card .metric-content p');
        const metricTrends = document.querySelectorAll('.metric-card .metric-content .metric-trend');

        if (role === 'STAFF') {
            // Staff-specific metrics: Focus on queue management
            if (metricValues.length >= 4) {
                metricValues[0].textContent = terdaftarCount;
                metricValues[1].textContent = inQueueCount;
                metricValues[2].textContent = todayCount;
                metricValues[3].textContent = totalPatients;
            }
            if (metricLabels.length >= 4) {
                metricLabels[0].textContent = 'Pasien Terdaftar';
                metricLabels[1].textContent = 'Dalam Antrian';
                metricLabels[2].textContent = 'Total Hari Ini';
                metricLabels[3].textContent = 'Total Pasien';
            }
            if (metricTrends.length >= 4) {
                metricTrends[0].textContent = 'Belum masuk antrian';
                metricTrends[1].textContent = 'Menunggu dokter';
                metricTrends[2].textContent = `${selesaiCount} sudah selesai`;
                metricTrends[3].textContent = 'Semua pasien';
            }
        } else if (role === 'DOCTOR') {
            // Doctor-specific metrics: Focus on examinations
            if (metricValues.length >= 4) {
                metricValues[0].textContent = inQueueCount;
                metricValues[1].textContent = selesaiCount;
                metricValues[2].textContent = todayCount;
                metricValues[3].textContent = totalPatients;
            }
            if (metricLabels.length >= 4) {
                metricLabels[0].textContent = 'Menunggu Periksa';
                metricLabels[1].textContent = 'Selesai Hari Ini';
                metricLabels[2].textContent = 'Total Kunjungan';
                metricLabels[3].textContent = 'Total Pasien';
            }
            if (metricTrends.length >= 4) {
                metricTrends[0].textContent = 'Siap diperiksa';
                metricTrends[1].textContent = 'Pemeriksaan selesai';
                metricTrends[2].textContent = `${inQueueCount} dalam antrian`;
                metricTrends[3].textContent = 'Semua pasien';
            }
        } else {
            // Admin metrics: Full overview
            if (metricValues.length >= 4) {
                metricValues[0].textContent = totalPatients;
                metricValues[1].textContent = totalDoctors;
                metricValues[2].textContent = todayCount;
                metricValues[3].textContent = lowStockMedicines;
            }
            if (metricTrends.length >= 3) {
                metricTrends[2].textContent = `${inQueueCount} dalam antrian`;
            }
        }

        console.log('Dashboard metrics loaded:', { role, totalPatients, totalDoctors, todayCount, lowStockMedicines, inQueueCount });
    } catch (e) {
        console.error('Failed to load metrics', e);
    }
}

// ===== LOAD CHARTS =====
function loadCharts() {
    // This is where you would integrate chart libraries like Chart.js
    console.log('Charts initialized (placeholder)');
}

// ===== LOAD TABLES =====
async function loadTables() {
    try {
        console.log('Loading dashboard tables...');

        // Load Recent Appointments
        const appointments = await fetchAPI('/janji-temu');
        const recentAppointments = appointments.slice(0, 5); // Take first 5
        const appTable = document.querySelectorAll('.table-card tbody')[0];
        if (appTable) {
            // Use global render function from common.js if available
            // logic is in renderAppointmentRows
            appTable.innerHTML = renderAppointmentRows(recentAppointments);
        }

        // Load Low Stock Medicines
        const medicines = await fetchAPI('/obat');
        const lowStock = medicines.filter(m => m.stock < 50).slice(0, 5);
        const medTable = document.querySelectorAll('.table-card tbody')[1];
        if (medTable) {
            medTable.innerHTML = renderMedicineRows(lowStock);
        }
    } catch (e) {
        console.error('Failed to load dashboard tables', e);
    }
}

// ===== EXPORT DATA =====
function exportToExcel() {
    showAlert('Exporting to Excel...', 'info');
    // Implement export functionality
}

// ===== PRINT =====
function printDashboard() {
    window.print();
}

// ===== REFRESH DATA =====
function refreshData() {
    showAlert('Refreshing data...', 'info');
    setTimeout(() => {
        initializeDashboard();
        showAlert('Data refreshed successfully', 'success');
    }, 1000);
}