// ===== API CONFIGURATION =====
const API_URL = 'http://localhost:8080/api';

async function fetchAPI(endpoint, options = {}) {
    try {
        const response = await fetch(`${API_URL}${endpoint}`, {
            headers: {
                'Content-Type': 'application/json',
                ...options.headers
            },
            ...options
        });

        if (!response.ok) {
            // Try to read error body for better debugging
            const errorBody = await response.text();
            console.error('[API Error] Status:', response.status, 'Body:', errorBody);
            throw new Error(`API Error: ${response.status} - ${errorBody || response.statusText}`);
        }

        const text = await response.text();
        return text ? JSON.parse(text) : {};
    } catch (error) {
        console.error('Fetch error:', error);
        showAlert('Terjadi kesalahan koneksi ke server: ' + error.message, 'error');
        throw error;
    }
}

// ===== ROLE DEFINITIONS =====
const ROLES = {
    ADMIN: 'ADMIN',
    DOCTOR: 'DOCTOR',
    STAFF: 'STAFF'
};

const PERMISSIONS = {
    [ROLES.ADMIN]: {
        pages: ['beranda.html', 'pasien.html', 'dokter.html', 'janji_temu.html', 'resep.html', 'obat.html', 'laporan.html', 'pengguna.html', 'antrian.html', 'pemeriksaan.html', 'rekam_medis.html'],
        canDelete: true,
        canEdit: true,
        canAdd: true,
        canFillDiagnosis: false, // Admin tidak ikut pelayanan medis
        readOnlyMedicines: false
    },
    [ROLES.DOCTOR]: {
        pages: ['beranda.html', 'antrian.html', 'pemeriksaan.html', 'resep.html', 'obat.html', 'pasien.html', 'rekam_medis.html'],
        canDelete: false, // Dokter tidak boleh menghapus data pasien
        canEdit: true,
        canAdd: true,
        canFillDiagnosis: true, // Only Doctor can fill diagnosis
        readOnlyMedicines: true,
        readOnlyDoctors: true,
        readOnlyPatients: true // Can view but not modify patient master data
    },
    [ROLES.STAFF]: {
        pages: ['beranda.html', 'pasien.html', 'antrian.html', 'dokter.html'],
        canDelete: false,
        canEdit: true, // For vitals/queue
        canAdd: true, // Register patient
        canFillDiagnosis: false, // Staff tidak boleh mengisi diagnosa
        canInputVitals: true,
        readOnlyMedicines: true,
        readOnlyDoctors: true,
        readOnlyPrescriptions: true
    }
};

// ===== CHECK AUTHENTICATION =====
function checkAuth() {
    const currentUser = sessionStorage.getItem('currentUser');
    console.log('[DEBUG] checkAuth - Session Storage:', currentUser);

    if (!currentUser) {
        console.log('[DEBUG] checkAuth - No user found');
        const path = window.location.pathname;

        // Strict check to ensure we don't loop on index
        if (!path.endsWith('index.html') && !path.endsWith('/') && !path.includes('login')) {
            console.log('[DEBUG] checkAuth - Redirecting to index.html from', path);
            // alert('Debug: Redirecting to login because no session found on ' + path);
            window.location.href = 'index.html';
        }
        return null; // Stop execution
    }

    try {
        const user = JSON.parse(currentUser);
        console.log('[DEBUG] checkAuth - User found:', user);

        // Check Page Access
        const path = window.location.pathname.split('/').pop();
        if (path && path !== 'index.html' && path !== '') {
            const userRole = (user.role || '').toUpperCase(); // Normalize
            const allowedPages = PERMISSIONS[userRole]?.pages || [];

            console.log(`[DEBUG] Page: ${path}, Role: ${userRole}, Allowed:`, allowedPages);

            const pageName = path.split('?')[0];

            const isAllowed = allowedPages.some(p => pageName.includes(p));

            if (!isAllowed && pageName !== 'beranda.html') {
                if (pageName.includes('laporan') && !allowedPages.includes('laporan.html')) {
                    alert('Akses Ditolak');
                    window.location.href = 'beranda.html';
                    return null;
                }
                // Fallback for strict mode if we enable it later
                // if (!isAllowed) window.location.href = 'dashboard.html';
            }
        }
        return user;
    } catch (e) {
        console.error('[DEBUG] checkAuth - JSON Parse Error', e);
        sessionStorage.removeItem('currentUser');
        window.location.href = 'index.html';
        return null;
    }
}

function getCurrentRole() {
    const user = checkAuth();
    return user ? user.role : null;
}

function getCurrentDoctorId() {
    const user = checkAuth();
    return user ? user.doctorId : null;
}

function getCurrentUser() {
    const currentUser = sessionStorage.getItem('currentUser');
    return currentUser ? JSON.parse(currentUser) : null;
}

function applyRolePermissions() {
    const user = checkAuth();
    if (!user) return;

    const role = (user.role || '').toUpperCase();
    const perms = PERMISSIONS[role];

    // 1. Sidebar Filtering
    const menuItems = document.querySelectorAll('.sidebar-nav .menu-list li a');
    menuItems.forEach(item => {
        const href = item.getAttribute('href');
        if (href && href !== '#') {
            const isAllowed = perms.pages.some(p => href.includes(p));
            if (!isAllowed) {
                item.parentElement.style.display = 'none';
            }
        }
    });

    // Special: Show User Management for Admin
    if (role === ROLES.ADMIN) {
        const userMenu = document.querySelector('.menu-item-users');
        if (userMenu) userMenu.style.display = 'block';
    }

    // 2. Hide "Add" buttons if necessary
    // Admin: All Add
    // Doctor: No Add Doctor, No Add Medicine. Add Prescription/Appointment OK. Add Patient? Prompt says "Tidak bisa menghapus", doesn't say "Tidak bisa menambah". But Staff is "Input data pasien". Doctor "Melihat daftar". 
    // Let's restrict Add Patient for Doctor to be safe, or allow. Usually Front Desk adds. Doctor just treats.

    if (role === ROLES.DOCTOR) {
        hideElementByText('button', 'Tambah Pasien');
        hideElementByText('button', 'Tambah Dokter');
        hideElementByText('button', 'Tambah Obat');
        // Doctor can Add Prescription
    }

    if (role === ROLES.STAFF) {
        hideElementByText('button', 'Tambah Dokter');
        hideElementByText('button', 'Tambah Obat');
        hideElementByText('button', 'Tambah Resep'); // Staff shouldn't prescribe
    }
}

function hideElementByText(selector, text) {
    const elements = document.querySelectorAll(selector);
    elements.forEach(el => {
        if (el.textContent.includes(text)) {
            el.style.display = 'none';
        }
    });
}

// ===== LOGOUT FUNCTION =====
function logout() {
    if (confirm('Are you sure you want to logout?')) {
        sessionStorage.removeItem('currentUser');
        localStorage.removeItem('username');
        localStorage.removeItem('role');
        window.location.href = 'index.html';
    }
}

// ===== TOGGLE SIDEBAR =====
function toggleSidebar() {
    const sidebar = document.querySelector('.sidebar');
    if (sidebar) {
        sidebar.classList.toggle('active');
    }
}

// ===== SHOW ALERT =====
function showAlert(message, type = 'info') {
    const existingAlert = document.querySelector('.alert');
    if (existingAlert) {
        existingAlert.remove();
    }

    const alert = document.createElement('div');
    alert.className = `alert alert-${type}`;

    const iconMap = {
        success: 'fa-check-circle',
        error: 'fa-times-circle',
        warning: 'fa-exclamation-circle',
        info: 'fa-info-circle'
    };

    alert.innerHTML = `
        <i class="fas ${iconMap[type]}"></i>
        <span>${message}</span>
    `;

    document.body.appendChild(alert);

    setTimeout(() => {
        alert.remove();
    }, 5000);
}

// ===== FORMAT HELPERS =====
function formatDate(dateString) {
    if (!dateString) return '-';
    const options = { year: 'numeric', month: 'long', day: 'numeric' };
    return new Date(dateString).toLocaleDateString('id-ID', options);
}

function formatCurrency(amount) {
    return new Intl.NumberFormat('id-ID', { style: 'currency', currency: 'IDR' }).format(amount);
}

// ===== PAGE LOADERS =====
async function loadPageData() {
    const path = window.location.pathname;

    if (path.includes('pasien.html')) {
        await loadPatients();
    } else if (path.includes('dokter.html')) {
        await loadDoctors();
    } else if (path.includes('janji_temu.html')) {
        await loadAppointments();
    } else if (path.includes('obat.html')) {
        await loadMedicines();
    } else if (path.includes('resep.html')) {
        await loadPrescriptions();
    }
}

// --- Patients ---
async function loadPatients() {
    try {
        const patients = await fetchAPI('/pasien');
        const tbody = document.querySelector('#patientsTableBody'); // Specific ID
        if (!tbody) {
            const table = document.querySelector('table tbody'); // Fallback
            if (table) table.innerHTML = renderPatientRows(patients);
            return;
        }
        tbody.innerHTML = renderPatientRows(patients);
    } catch (e) { console.error(e); }
}

function renderPatientRows(patients) {
    const role = getCurrentRole();
    const canDelete = PERMISSIONS[role]?.canDelete;

    return patients.map(p => `
        <tr>
            <td>P${String(p.id).padStart(3, '0')}</td>
            <td>${p.firstName} ${p.lastName}</td>
            <td>${p.gender}</td>
            <td>${p.phoneNumber}</td>
            <td>${formatDate(p.lastVisitDate)}</td>
            <td>
                <button class="btn-action" title="View"><i class="fas fa-eye"></i></button>
                <button class="btn-action" onclick="editItem('pasien', ${p.id})" title="Edit"><i class="fas fa-edit"></i></button>
                ${canDelete ? `<button class="btn-action" onclick="deleteItem('pasien', ${p.id})" title="Delete" style="color: var(--error-color);"><i class="fas fa-trash"></i></button>` : ''}
            </td>
        </tr>
    `).join('');
}

// --- Doctors ---
async function loadDoctors() {
    try {
        const doctors = await fetchAPI('/dokter');
        const tbody = document.querySelector('table tbody');
        if (!tbody) return;

        const role = getCurrentRole();
        const readOnly = PERMISSIONS[role]?.readOnlyDoctors;
        const canDelete = PERMISSIONS[role]?.canDelete;

        tbody.innerHTML = doctors.map(d => `
            <tr>
                <td>D${String(d.id).padStart(3, '0')}</td>
                <td>Dr. ${d.firstName} ${d.lastName}</td>
                <td>${d.specialization}</td>
                <td>${d.phoneNumber}</td>
                <td>${d.schedule}</td>
                <td><span class="badge badge-success">Active</span></td>
                <td>
                    ${!readOnly ? `<button class="btn-action" onclick="editItem('dokter', ${d.id})"><i class="fas fa-edit"></i></button>` : ''}
                    ${canDelete ? `<button class="btn-action" onclick="deleteItem('dokter', ${d.id})" style="color: var(--error-color);"><i class="fas fa-trash"></i></button>` : ''}
                </td>
            </tr>
        `).join('');
    } catch (e) { console.error(e); }
}

// --- Appointments ---
async function loadAppointments() {
    try {
        const apps = await fetchAPI('/janji-temu');
        const tbody = document.querySelector('table tbody');
        if (!tbody) return;

        const role = getCurrentRole();
        const canDelete = PERMISSIONS[role]?.canDelete;

        tbody.innerHTML = apps.map(a => `
            <tr>
                <td>APP${String(a.id).padStart(3, '0')}</td>
                <td>${a.patient ? a.patient.firstName + ' ' + a.patient.lastName : 'Unknown'}</td>
                <td>${a.doctor ? 'Dr. ' + a.doctor.firstName : 'Unknown'}</td>
                <td>${formatDate(a.appointmentDate)}</td>
                <td>${a.appointmentTime}</td>
                <td><span class="badge badge-${getStatusBadge(a.status)}">${a.status}</span></td>
                <td>
                    <button class="btn-action" onclick="editItem('janji-temu', ${a.id})"><i class="fas fa-edit"></i></button>
                    ${canDelete ? `<button class="btn-action" onclick="deleteItem('janji-temu', ${a.id})" style="color: var(--error-color);"><i class="fas fa-trash"></i></button>` : ''}
                </td>
            </tr>
        `).join('');
    } catch (e) { console.error(e); }
}

function getStatusBadge(status) {
    if (status === 'CONFIRMED') return 'success';
    if (status === 'PENDING') return 'warning';
    if (status === 'CANCELLED') return 'error';
    return 'primary';
}

// --- Medicines ---
async function loadMedicines() {
    try {
        const meds = await fetchAPI('/obat');
        const tbody = document.querySelector('table tbody');
        if (!tbody) return;

        const role = getCurrentRole();
        const readOnly = PERMISSIONS[role]?.readOnlyMedicines;
        const canDelete = PERMISSIONS[role]?.canDelete;

        tbody.innerHTML = meds.map(m => `
            <tr>
                <td>M${String(m.id).padStart(3, '0')}</td>
                <td>${m.name}</td>
                <td>${m.category}</td>
                <td>${m.stock}</td>
                <td>${formatCurrency(m.price)}</td>
                <td><span class="badge badge-${m.stock < 50 ? 'warning' : 'success'}">${m.stock < 50 ? 'Low Stock' : 'In Stock'}</span></td>
                <td>
                    ${!readOnly ? `<button class="btn-action" onclick="editItem('obat', ${m.id})"><i class="fas fa-edit"></i></button>` : ''}
                    ${canDelete ? `<button class="btn-action" onclick="deleteItem('obat', ${m.id})" style="color: var(--error-color);"><i class="fas fa-trash"></i></button>` : ''}
                </td>
            </tr>
        `).join('');
    } catch (e) { console.error(e); }
}

// --- Prescriptions ---
async function loadPrescriptions() {
    try {
        const prescriptions = await fetchAPI('/resep');
        const tbody = document.querySelector('table tbody');
        if (!tbody) return;

        const role = getCurrentRole();
        const canDelete = PERMISSIONS[role]?.canDelete;
        const readOnly = PERMISSIONS[role]?.readOnlyPrescriptions;

        tbody.innerHTML = prescriptions.map(p => `
            <tr>
                <td>RX${String(p.id).padStart(3, '0')}</td>
                <td>${p.appointment && p.appointment.patient ? p.appointment.patient.firstName : 'Unknown'}</td>
                 <td>${p.appointment && p.appointment.doctor ? 'Dr. ' + p.appointment.doctor.firstName : 'Unknown'}</td>
                <td>${formatDate(p.createdAt)}</td>
                <td><span class="badge badge-success">${p.status || 'Active'}</span></td>
                <td>
                    ${!readOnly ? `<button class="btn-action" onclick="editItem('resep', ${p.id})"><i class="fas fa-edit"></i></button>` : ''}
                    ${canDelete ? `<button class="btn-action" onclick="deleteItem('resep', ${p.id})" style="color: var(--error-color);"><i class="fas fa-trash"></i></button>` : ''}
                </td>
            </tr>
        `).join('');
    } catch (e) { console.error(e); }
}


// ===== MODAL FUNCTIONS =====
function openModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.style.display = 'block';
    }
}

function closeModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.style.display = 'none';
        // Reset form if exists inside
        const form = modal.querySelector('form');
        if (form) form.reset();
    }
}

// Close modal when clicking outside
window.onclick = function (event) {
    if (event.target.classList.contains('modal')) {
        event.target.style.display = 'none';
        // Optional: validation reset?
    }
}

function resetModalForm(modalId) {
    const modal = document.getElementById(modalId);
    if (!modal) return;

    const form = modal.querySelector('form');
    if (form) {
        form.reset();
        // Remove hidden ID field
        const idInput = form.querySelector('input[name="id"]');
        if (idInput) idInput.remove();

        // Reset Title if it was changed by Edit
        const title = modal.querySelector('.modal-header h2');
        if (title && title.textContent.includes('Edit')) {
            title.textContent = title.textContent.replace('Edit', 'Tambah').trim();
            if (!title.textContent.includes('Baru')) {
                title.textContent += ' Baru';
            }
        }
    }
}

function openAddModal(modalId) {
    console.log(`[DEBUG] Opening Add Modal: ${modalId}`);
    resetModalForm(modalId);
    openModal(modalId);
}

// ===== GENERIC FORM HANDLER =====
async function handleFormSubmit(event, resource) {
    console.log(`[DEBUG] Handling submit for ${resource}`);
    event.preventDefault();
    const form = event.target;
    // Get ID if editing
    const idInput = form.querySelector('input[name="id"]');
    const id = idInput ? idInput.value : null;

    const formData = new FormData(form);
    const data = Object.fromEntries(formData.entries());
    const submitBtn = form.querySelector('button[type="submit"]');
    const originalText = submitBtn.innerHTML;

    // Convert numeric strings to numbers if needed (backend might strict match)
    // For now relies on backend robust parsing or proper input types

    const method = id ? 'PUT' : 'POST';
    const endpoint = id ? `/${resource}/${id}` : `/${resource}`;

    try {
        submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Saving...';
        submitBtn.disabled = true;

        await fetchAPI(endpoint, {
            method: method,
            body: JSON.stringify(data)
        });

        showAlert('Data berhasil disimpan!', 'success');
        closeModal(form.closest('.modal').id);
        loadPageData(); // Reload table
    } catch (error) {
        console.error('Submit error:', error);
        showAlert('Gagal menyimpan data.', 'error');
    } finally {
        submitBtn.innerHTML = originalText;
        submitBtn.disabled = false;
    }
}

// ===== GENERIC EDIT =====
async function editItem(resource, id) {
    try {
        const item = await fetchAPI(`/${resource}/${id}`);

        // Determine modal ID based on resource
        let modalId = '';
        if (resource === 'pasien') modalId = 'addPatientModal';
        if (resource === 'doctors' || resource === 'dokter') modalId = 'addDoctorModal'; // Handle both just in case
        if (resource === 'obat') modalId = 'addMedicineModal';
        if (resource === 'janji-temu') modalId = 'addAppointmentModal';
        if (resource === 'resep') modalId = 'addPrescriptionModal';
        if (resource === 'pengguna' || resource === 'users') modalId = 'addUserModal';

        if (!modalId) return;

        const modal = document.getElementById(modalId);
        if (modal) {
            // Change title
            const title = modal.querySelector('.modal-header h2');
            if (title) title.textContent = title.textContent.replace('Tambah', 'Edit').replace('Buat', 'Edit').replace('Baru', '');

            // Reset form first
            const form = modal.querySelector('form');
            form.reset();

            // Populate fields
            // Add hidden ID field if not exists
            let idField = form.querySelector('input[name="id"]');
            if (!idField) {
                idField = document.createElement('input');
                idField.type = 'hidden';
                idField.name = 'id';
                form.appendChild(idField);
            }
            idField.value = item.id;

            // Fill other inputs
            Object.keys(item).forEach(key => {
                const val = item[key];

                // 1. Direct match
                const input = form.querySelector(`[name="${key}"]`);
                if (input) {
                    if (input.type === 'date' && val) {
                        input.value = val.split('T')[0];
                    } else if (input.type !== 'file') {
                        input.value = val;
                    }
                }

                // 2. Nested Object match
                if (val && typeof val === 'object' && !Array.isArray(val)) {
                    const idInput = form.querySelector(`[name="${key}Id"]`);
                    if (idInput && val.id) {
                        idInput.value = val.id;
                    }
                }

                // 3. Array match (for multi-selects)
                if (Array.isArray(val)) {
                    const select = form.querySelector(`select[name="${key}"]`) || form.querySelector(`select[name="${key}Ids"]`);
                    if (select && select.multiple) {
                        const ids = val.map(v => v.id ? String(v.id) : String(v));
                        Array.from(select.options).forEach(opt => {
                            opt.selected = ids.includes(opt.value);
                        });
                    }
                }
            });

            openModal(modalId);
        }
    } catch (e) {
        console.error('Edit error:', e);
        showAlert('Gagal memuat data untuk edit', 'error');
    }
}

// ===== GENERIC DELETE =====
async function deleteItem(resource, id) {
    if (confirm('Yakin ingin menghapus data ini?')) {
        try {
            await fetchAPI(`/${resource}/${id}`, { method: 'DELETE' });
            showAlert('Data berhasil dihapus', 'success');
            loadPageData(); // Reload table
        } catch (e) {
            console.error(e);
            showAlert('Gagal menghapus data', 'error');
        }
    }
}

// ===== ADD ALERT STYLES =====
const style = document.createElement('style');
style.textContent = `
    .alert { position: fixed; top: 20px; right: 20px; max-width: 400px; padding: 16px 20px; border-radius: 8px; display: flex; align-items: center; gap: 12px; font-size: 14px; box-shadow: 0 10px 15px rgba(0, 0, 0, 0.1); z-index: 9999; animation: slideIn 0.3s ease-out; }
    @keyframes slideIn { from { transform: translateX(400px); opacity: 0; } to { transform: translateX(0); opacity: 1; } }
    .alert-success { background-color: #27AE60; color: white; }
    .alert-error { background-color: #E74C3C; color: white; }
    .alert-warning { background-color: #E67E22; color: white; }
    .alert-info { background-color: #3498DB; color: white; }
    .alert i { font-size: 18px; }
    @media (max-width: 480px) { .alert { left: 12px; right: 12px; max-width: none; } }
`;
document.head.appendChild(style);

// ===== INITIALIZE ON PAGE LOAD =====
document.addEventListener('DOMContentLoaded', function () {
    const user = checkAuth();
    if (user) {
        const userNameElement = document.getElementById('userName');
        if (userNameElement) {
            userNameElement.textContent = user.username.charAt(0).toUpperCase() + user.username.slice(1);
        }

        // Load data specific to the page
        loadPageData();

        // Apply RBAC
        applyRolePermissions();
    }

    // Sidebar toggle logic...
    document.addEventListener('click', function (event) {
        const sidebar = document.querySelector('.sidebar');
        const toggleBtn = document.querySelector('.menu-toggle');
        if (sidebar && toggleBtn && sidebar.classList.contains('active')) {
            if (!sidebar.contains(event.target) && !toggleBtn.contains(event.target)) {
                sidebar.classList.remove('active');
            }
        }
    });
});