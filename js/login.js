// ===== PASSWORD TOGGLE FUNCTION =====
function togglePassword() {
    const passwordInput = document.getElementById('password');
    const toggleBtn = document.querySelector('.toggle-password');

    if (passwordInput.type === 'password') {
        passwordInput.type = 'text';
        toggleBtn.innerHTML = '<i class="fas fa-eye-slash"></i>';
    } else {
        passwordInput.type = 'password';
        toggleBtn.innerHTML = '<i class="fas fa-eye"></i>';
    }
}

// ===== LOGIN FORM HANDLER =====
document.addEventListener('DOMContentLoaded', function () {
    const loginForm = document.getElementById('loginForm');

    if (loginForm) {
        console.log('Login form found, attaching listener');
        loginForm.addEventListener('submit', function (e) {
            e.preventDefault();
            console.log('Form submitted');

            // Show loading state
            const submitBtn = loginForm.querySelector('button[type="submit"]');
            const originalBtnText = submitBtn.innerHTML;
            submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Loading...';
            submitBtn.disabled = true;

            const username = document.getElementById('username').value;
            const password = document.getElementById('password').value;

            const remember = document.getElementById('remember').checked;

            // Validation
            if (!username || !password) {
                showAlert('Semua field harus diisi!', 'error');
                resetBtn(submitBtn, originalBtnText);
                return;
            }

            // Check if fetchAPI is available
            if (typeof fetchAPI === 'undefined') {
                alert('System Error: common.js not loaded. Please refresh the page.');
                resetBtn(submitBtn, originalBtnText);
                return;
            }

            // Call API
            console.log('Calling API...');
            fetchAPI('/otentikasi/login', {
                method: 'POST',
                body: JSON.stringify({ username, password })
            })
                .then(user => {
                    console.log('Login success', user);

                    if (!user.role) {
                        throw new Error('User role is missing from response');
                    }

                    // If successful
                    if (remember) {
                        localStorage.setItem('username', username);
                    }

                    // Store session
                    sessionStorage.setItem('currentUser', JSON.stringify({
                        username: user.username,
                        role: user.role,
                        doctorId: user.associatedPersonId || null,
                        token: 'dummy-token'
                    }));

                    // alert('Debug: Storage set. User: ' + user.username + ', Role: ' + user.role); // Uncomment for extreme debugging

                    showAlert('Login berhasil! Redirecting...', 'success');

                    setTimeout(() => {
                        window.location.href = 'beranda.html';
                    }, 1000);
                })
                .catch(err => {
                    console.error('Login error', err);
                    showAlert('Login Gagal: Periksa Username/Password atau koneksi server.', 'error');
                    resetBtn(submitBtn, originalBtnText);
                });
        });
    }

    // Auto-fill remembered username
    const rememberedUsername = localStorage.getItem('username');
    if (rememberedUsername) {
        document.getElementById('username').value = rememberedUsername;
        document.getElementById('remember').checked = true;
    }
});

function resetBtn(btn, originalText) {
    btn.innerHTML = originalText;
    btn.disabled = false;
}

// ===== KEYBOARD NAVIGATION =====
document.addEventListener('keydown', function (e) {
    if (e.key === 'Enter') {
        const loginForm = document.getElementById('loginForm');
        if (loginForm && e.target.tagName !== 'TEXTAREA') {
            loginForm.dispatchEvent(new Event('submit'));
        }
    }
});