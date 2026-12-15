const BASE_URL = 'http://localhost:9000';

const api = {
    // Helper function for API calls
    async fetch(endpoint, options = {}) {
        const token = localStorage.getItem('jwt_token');
        
        const defaultHeaders = {
            'Content-Type': 'application/json',
            ...(token ? { 'Authorization': `Bearer ${token}` } : {})
        };

        const config = {
            ...options,
            headers: {
                ...defaultHeaders,
                ...options.headers
            }
        };

        try {
            const response = await fetch(`${BASE_URL}${endpoint}`, config);
            
            if (response.status === 401 || response.status === 403) {
                // Token might be expired or invalid
                localStorage.removeItem('jwt_token');
                localStorage.removeItem('user');
                window.location.href = 'login.html';
                throw new Error('Authentication failed. Please login again.');
            }

            const isJson = response.headers.get('content-type')?.includes('application/json');
            const data = isJson ? await response.json() : await response.text();

            if (!response.ok) {
                throw new Error(data.message || 'Something went wrong');
            }

            return data;
        } catch (error) {
            console.error(`API Error (${endpoint}):`, error);
            throw error;
        }
    },

    // Authentication
    async login(email, password) {
        const data = await this.fetch('/users/login', {
            method: 'POST',
            body: JSON.stringify({ email, password })
        });
        
        if (data && data.token) {
            localStorage.setItem('jwt_token', data.token);
            // Decode simple token or store user
            // In a real app we'd decode JWT, but we can fetch user profile or save basic info
            return data;
        }
        return data;
    },

    async register(name, email, password) {
        return await this.fetch('/users/register', {
            method: 'POST',
            body: JSON.stringify({ name, email, password })
        });
    },

    logout() {
        localStorage.removeItem('jwt_token');
        localStorage.removeItem('user');
        window.location.href = 'login.html';
    },

    // Products
    async getProducts() {
        return await this.fetch('/products', { method: 'GET' });
    },

    async getProduct(id) {
        return await this.fetch(`/products/${id}`, { method: 'GET' });
    },

    // Cart
    async addToCart(userId, productId, quantity = 1) {
        return await this.fetch('/carts', {
            method: 'POST',
            body: JSON.stringify({
                quantity,
                user: { id: userId },
                product: { id: productId }
            })
        });
    },

    async getCart(userId) {
        return await this.fetch(`/carts/user/${userId}`, { method: 'GET' });
    },

    async removeFromCart(cartId) {
        return await this.fetch(`/carts/${cartId}`, { method: 'DELETE' });
    },

    // Categories
    async getCategories() {
        return await this.fetch('/categories', { method: 'GET' });
    },

    // Orders
    async placeOrder(userId) {
        return await this.fetch(`/orders/place/${userId}`, { method: 'POST' });
    },

    async getOrders(userId) {
        return await this.fetch(`/orders/user/${userId}`, { method: 'GET' });
    }
};

window.api = api;
