// Utility functions
const utils = {
    showToast(message, type = 'success') {
        const toast = document.createElement('div');
        toast.className = `toast ${type}`;
        toast.textContent = message;
        
        document.body.appendChild(toast);
        
        setTimeout(() => toast.classList.add('show'), 10);
        
        setTimeout(() => {
            toast.classList.remove('show');
            setTimeout(() => toast.remove(), 300);
        }, 3000);
    },

    formatCurrency(amount) {
        return new Intl.NumberFormat('en-IN', {
            style: 'currency',
            currency: 'INR'
        }).format(amount);
    },

    checkAuth() {
        const token = localStorage.getItem('jwt_token');
        return !!token;
    },

    getUser() {
        // For simplicity, we just store standard user ID or parse it from somewhere.
        // In a real app we decode JWT. For now, we will store a mock user ID or fetch profile
        const userStr = localStorage.getItem('user');
        return userStr ? JSON.parse(userStr) : null;
    }
};

// Main App Logic
const app = {
    init() {
        this.updateNav();
        
        // Setup global logout handler
        const logoutBtn = document.getElementById('logout-btn');
        if (logoutBtn) {
            logoutBtn.addEventListener('click', (e) => {
                e.preventDefault();
                api.logout();
            });
        }
    },

    updateNav() {
        const isAuthenticated = utils.checkAuth();
        const authLinks = document.querySelectorAll('.auth-link');
        const guestLinks = document.querySelectorAll('.guest-link');
        
        if (isAuthenticated) {
            authLinks.forEach(el => el.style.display = 'inline-block');
            guestLinks.forEach(el => el.style.display = 'none');
        } else {
            authLinks.forEach(el => el.style.display = 'none');
            guestLinks.forEach(el => el.style.display = 'inline-block');
        }
    },

    async loadProducts() {
        const grid = document.getElementById('products-grid');
        if (!grid) return;
        
        grid.innerHTML = '<div class="spinner"></div>';
        
        try {
            const products = await api.getProducts();
            
            if (products.length === 0) {
                grid.innerHTML = '<p style="grid-column: 1/-1; text-align: center;">No products found.</p>';
                return;
            }
            
            grid.innerHTML = products.map(product => `
                <div class="product-card glass">
                    <div class="product-image">
                        <i class="fas ${this.getIconForCategory(product.category?.name)}"></i>
                    </div>
                    <div class="product-info">
                        <div class="product-category">${product.category?.name || 'General'}</div>
                        <h3 class="product-title">${product.name}</h3>
                        <div class="product-price">${utils.formatCurrency(product.price)}</div>
                        <div class="product-footer">
                            <button class="btn btn-primary" onclick="app.addToCart(${product.id})">
                                <i class="fas fa-shopping-cart"></i> Add to Cart
                            </button>
                        </div>
                    </div>
                </div>
            `).join('');
            
        } catch (error) {
            grid.innerHTML = '<p style="color: var(--danger); grid-column: 1/-1; text-align: center;">Failed to load products.</p>';
            utils.showToast(error.message, 'error');
        }
    },

    getIconForCategory(categoryName) {
        const icons = {
            'Electronics': 'fa-laptop',
            'Mobile': 'fa-mobile-alt',
            'Clothing': 'fa-tshirt',
            'Books': 'fa-book'
        };
        return icons[categoryName] || 'fa-box';
    },

    async addToCart(productId) {
        if (!utils.checkAuth()) {
            utils.showToast('Please login to add items to cart', 'error');
            setTimeout(() => window.location.href = 'login.html', 1500);
            return;
        }
        
        // Mocking user ID for now since we don't have a /users/me endpoint configured easily
        // In reality, user ID should be extracted from decoded JWT
        // I will use ID 1 for demonstration if user is not stored
        let user = utils.getUser();
        let userId = user ? user.id : 1; 
        
        try {
            await api.addToCart(userId, productId, 1);
            utils.showToast('Item added to cart!');
        } catch (error) {
            utils.showToast(error.message, 'error');
        }
    },

    async loadCart() {
        const cartContainer = document.getElementById('cart-items');
        const summaryTotal = document.getElementById('summary-total');
        if (!cartContainer) return;
        
        if (!utils.checkAuth()) {
            window.location.href = 'login.html';
            return;
        }

        cartContainer.innerHTML = '<div class="spinner"></div>';
        
        let user = utils.getUser();
        let userId = user ? user.id : 1; 

        try {
            const cartItems = await api.getCart(userId);
            
            if (!cartItems || cartItems.length === 0) {
                cartContainer.innerHTML = '<p>Your cart is empty.</p>';
                if(summaryTotal) summaryTotal.textContent = utils.formatCurrency(0);
                return;
            }
            
            let total = 0;
            
            cartContainer.innerHTML = cartItems.map(item => {
                const itemTotal = item.quantity * item.product.price;
                total += itemTotal;
                
                return `
                <div class="cart-item glass" id="cart-item-${item.id}">
                    <div class="cart-item-img">
                        <i class="fas fa-box"></i>
                    </div>
                    <div class="cart-item-details">
                        <h3 style="margin-bottom: 0.5rem">${item.product.name}</h3>
                        <p style="color: var(--text-secondary); margin-bottom: 0.5rem">Price: ${utils.formatCurrency(item.product.price)} | Qty: ${item.quantity}</p>
                        <h4 style="color: var(--primary)">Total: ${utils.formatCurrency(itemTotal)}</h4>
                    </div>
                    <button class="btn btn-secondary" onclick="app.removeFromCart(${item.id})">
                        <i class="fas fa-trash"></i>
                    </button>
                </div>
                `;
            }).join('');
            
            if(summaryTotal) {
                summaryTotal.textContent = utils.formatCurrency(total);
            }
            
        } catch (error) {
            cartContainer.innerHTML = '<p style="color: var(--danger);">Failed to load cart.</p>';
            utils.showToast(error.message, 'error');
        }
    },
    
    async removeFromCart(cartId) {
        try {
            await api.removeFromCart(cartId);
            utils.showToast('Item removed from cart');
            const itemEl = document.getElementById(`cart-item-${cartId}`);
            if(itemEl) {
                itemEl.style.opacity = '0';
                setTimeout(() => {
                    itemEl.remove();
                    this.loadCart(); // Reload to update totals
                }, 300);
            } else {
                this.loadCart();
            }
        } catch (error) {
            utils.showToast(error.message, 'error');
        }
    },

    async checkout() {
        if (!utils.checkAuth()) {
            window.location.href = 'login.html';
            return;
        }

        let user = utils.getUser();
        let userId = user ? user.id : 1; 

        try {
            const btn = document.getElementById('checkout-btn');
            if (btn) btn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Processing...';
            
            await api.placeOrder(userId);
            utils.showToast('Order placed successfully!');
            setTimeout(() => {
                window.location.href = 'orders.html';
            }, 1500);
        } catch (error) {
            utils.showToast(error.message, 'error');
            const btn = document.getElementById('checkout-btn');
            if (btn) btn.innerHTML = 'Proceed to Checkout <i class="fas fa-arrow-right"></i>';
        }
    },

    async loadOrders() {
        const container = document.getElementById('orders-container');
        if (!container) return;
        
        if (!utils.checkAuth()) {
            window.location.href = 'login.html';
            return;
        }

        container.innerHTML = '<div class="spinner"></div>';
        
        let user = utils.getUser();
        let userId = user ? user.id : 1; 

        try {
            const orders = await api.getOrders(userId);
            
            if (!orders || orders.length === 0) {
                container.innerHTML = '<p>You have no orders yet.</p>';
                return;
            }
            
            container.innerHTML = orders.map(order => `
                <div class="glass" style="padding: 1.5rem; margin-bottom: 1.5rem;">
                    <div style="display: flex; justify-content: space-between; border-bottom: 1px solid var(--border); padding-bottom: 1rem; margin-bottom: 1rem;">
                        <h3>Order #${order.id}</h3>
                        <span style="color: var(--primary); font-weight: bold;">${utils.formatCurrency(order.totalAmount)}</span>
                    </div>
                    <div>
                        <p style="color: var(--text-secondary); margin-bottom: 1rem;">Items:</p>
                        ${order.cartItems.map(item => `
                            <div style="display: flex; justify-content: space-between; margin-bottom: 0.5rem; padding-left: 1rem; border-left: 2px solid var(--primary);">
                                <span>${item.product.name} (x${item.quantity})</span>
                                <span>${utils.formatCurrency(item.product.price * item.quantity)}</span>
                            </div>
                        `).join('')}
                    </div>
                </div>
            `).join('');
            
        } catch (error) {
            container.innerHTML = '<p style="color: var(--danger);">Failed to load orders.</p>';
            utils.showToast(error.message, 'error');
        }
    }
};

window.app = app;
window.utils = utils;

// Initialize when DOM is ready
document.addEventListener('DOMContentLoaded', () => {
    app.init();
    
    // Auto-load based on page
    if (document.getElementById('products-grid')) {
        app.loadProducts();
    }
    
    if (document.getElementById('cart-items')) {
        app.loadCart();
    }

    if (document.getElementById('orders-container')) {
        app.loadOrders();
    }
});
