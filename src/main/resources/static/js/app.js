// Main JavaScript file for Hiring Data Management System

document.addEventListener('DOMContentLoaded', function() {
    // Initialize all components
    initializePasswordToggle();
    initializeAlerts();
    initializeTooltips();
    initializeAnimations();
    initializeLoginForm();
});

// Password toggle functionality
function initializePasswordToggle() {
    const togglePassword = document.getElementById('togglePassword');
    const passwordField = document.getElementById('password');
    
    if (togglePassword && passwordField) {
        togglePassword.addEventListener('click', function() {
            const type = passwordField.getAttribute('type') === 'password' ? 'text' : 'password';
            passwordField.setAttribute('type', type);
            
            const icon = this.querySelector('i');
            icon.classList.toggle('fa-eye');
            icon.classList.toggle('fa-eye-slash');
        });
    }
}

// Auto-hide alerts after 5 seconds
function initializeAlerts() {
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        }, 5000);
    });
}

// Initialize Bootstrap tooltips
function initializeTooltips() {
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });
}

// Initialize animations
function initializeAnimations() {
    const animatedElements = document.querySelectorAll('.card, .alert');
    animatedElements.forEach(element => {
        element.classList.add('fade-in-up');
    });
}

// Initialize login form
function initializeLoginForm() {
    const loginForm = document.getElementById('loginForm');
    const emailField = document.getElementById('email');
    const passwordField = document.getElementById('password');
    
    if (loginForm) {
        // Form validation on submit
        loginForm.addEventListener('submit', function(e) {
            let isValid = true;
            
            // Clear previous errors
            FormValidation.clearFieldError(emailField);
            FormValidation.clearFieldError(passwordField);
            
            // Validate email
            if (!emailField.value.trim()) {
                FormValidation.showFieldError(emailField, 'Vui lòng nhập email!');
                isValid = false;
            } else if (!FormValidation.isValidEmail(emailField.value)) {
                FormValidation.showFieldError(emailField, 'Vui lòng nhập email hợp lệ!');
                isValid = false;
            }
            
            // Validate password
            if (!passwordField.value.trim()) {
                FormValidation.showFieldError(passwordField, 'Vui lòng nhập mật khẩu!');
                isValid = false;
            }
            
            if (!isValid) {
                e.preventDefault();
                return false;
            }
            
            // Show loading state
            const submitBtn = loginForm.querySelector('button[type="submit"]');
            const originalText = submitBtn.innerHTML;
            Utils.showLoading(submitBtn);
            
            // Reset loading state after form submission
            setTimeout(() => {
                Utils.hideLoading(submitBtn, originalText);
            }, 2000);
        });
        
        // Real-time validation
        if (emailField) {
            emailField.addEventListener('blur', function() {
                if (this.value.trim() && !FormValidation.isValidEmail(this.value)) {
                    FormValidation.showFieldError(this, 'Vui lòng nhập email hợp lệ!');
                } else {
                    FormValidation.clearFieldError(this);
                }
            });
        }
        
        if (passwordField) {
            passwordField.addEventListener('blur', function() {
                if (!this.value.trim()) {
                    FormValidation.showFieldError(this, 'Vui lòng nhập mật khẩu!');
                } else {
                    FormValidation.clearFieldError(this);
                }
            });
        }
    }
}

// Utility functions
const Utils = {
    // Show loading spinner
    showLoading: function(element) {
        if (element) {
            element.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span>Đang xử lý...';
            element.disabled = true;
        }
    },
    
    // Hide loading spinner
    hideLoading: function(element, originalText) {
        if (element) {
            element.innerHTML = originalText;
            element.disabled = false;
        }
    },
    
    // Show toast notification
    showToast: function(message, type = 'success') {
        const toastContainer = document.getElementById('toast-container') || this.createToastContainer();
        
        const toast = document.createElement('div');
        toast.className = `toast align-items-center text-white bg-${type} border-0`;
        toast.setAttribute('role', 'alert');
        toast.innerHTML = `
            <div class="d-flex">
                <div class="toast-body">
                    <i class="fas fa-${type === 'success' ? 'check-circle' : 'exclamation-circle'} me-2"></i>
                    ${message}
                </div>
                <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
            </div>
        `;
        
        toastContainer.appendChild(toast);
        
        const bsToast = new bootstrap.Toast(toast);
        bsToast.show();
        
        // Remove toast element after it's hidden
        toast.addEventListener('hidden.bs.toast', () => {
            toast.remove();
        });
    },
    
    // Create toast container if it doesn't exist
    createToastContainer: function() {
        const container = document.createElement('div');
        container.id = 'toast-container';
        container.className = 'toast-container position-fixed top-0 end-0 p-3';
        container.style.zIndex = '1055';
        document.body.appendChild(container);
        return container;
    },
    
    // Format date
    formatDate: function(date) {
        return new Intl.DateTimeFormat('vi-VN', {
            year: 'numeric',
            month: '2-digit',
            day: '2-digit',
            hour: '2-digit',
            minute: '2-digit'
        }).format(new Date(date));
    },
    
    // Format number with thousand separator
    formatNumber: function(number) {
        return new Intl.NumberFormat('vi-VN').format(number);
    },
    
    // Debounce function
    debounce: function(func, wait) {
        let timeout;
        return function executedFunction(...args) {
            const later = () => {
                clearTimeout(timeout);
                func(...args);
            };
            clearTimeout(timeout);
            timeout = setTimeout(later, wait);
        };
    }
};

// Form validation helpers
const FormValidation = {
    // Validate email
    isValidEmail: function(email) {
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return emailRegex.test(email);
    },
    
    // Validate password strength
    isStrongPassword: function(password) {
        const minLength = 8;
        const hasUpperCase = /[A-Z]/.test(password);
        const hasLowerCase = /[a-z]/.test(password);
        const hasNumbers = /\d/.test(password);
        const hasSpecialChar = /[!@#$%^&*(),.?":{}|<>]/.test(password);
        
        return password.length >= minLength && 
               hasUpperCase && 
               hasLowerCase && 
               hasNumbers && 
               hasSpecialChar;
    },
    
    // Show field error
    showFieldError: function(field, message) {
        const formGroup = field.closest('.mb-3');
        let errorDiv = formGroup.querySelector('.field-error');
        
        if (!errorDiv) {
            errorDiv = document.createElement('div');
            errorDiv.className = 'field-error text-danger small mt-1';
            formGroup.appendChild(errorDiv);
        }
        
        errorDiv.textContent = message;
        field.classList.add('is-invalid');
    },
    
    // Clear field error
    clearFieldError: function(field) {
        const formGroup = field.closest('.mb-3');
        const errorDiv = formGroup.querySelector('.field-error');
        
        if (errorDiv) {
            errorDiv.remove();
        }
        
        field.classList.remove('is-invalid');
    }
};

// API helpers
const API = {
    // Make API request
    request: async function(url, options = {}) {
        const defaultOptions = {
            headers: {
                'Content-Type': 'application/json',
            },
        };
        
        const config = { ...defaultOptions, ...options };
        
        try {
            const response = await fetch(url, config);
            
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            
            return await response.json();
        } catch (error) {
            console.error('API request failed:', error);
            throw error;
        }
    },
    
    // GET request
    get: function(url) {
        return this.request(url, { method: 'GET' });
    },
    
    // POST request
    post: function(url, data) {
        return this.request(url, {
            method: 'POST',
            body: JSON.stringify(data)
        });
    },
    
    // PUT request
    put: function(url, data) {
        return this.request(url, {
            method: 'PUT',
            body: JSON.stringify(data)
        });
    },
    
    // DELETE request
    delete: function(url) {
        return this.request(url, { method: 'DELETE' });
    }
};

// Export for global use
window.Utils = Utils;
window.FormValidation = FormValidation;
window.API = API;
