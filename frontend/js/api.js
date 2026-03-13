/**
 * A2Z E-Commerce — API Service Layer
 * Centralized fetch wrapper with JWT auth headers, error handling, and base URL config.
 */
const API_BASE = 'http://localhost:8081/api';

class ApiService {
    /**
     * Make an authenticated fetch request.
     */
    static async request(endpoint, options = {}) {
        const url = `${API_BASE}${endpoint}`;
        const token = localStorage.getItem('a2z_token');

        const headers = {
            'Content-Type': 'application/json',
            ...options.headers,
        };

        if (token) {
            headers['Authorization'] = `Bearer ${token}`;
        }

        try {
            const response = await fetch(url, {
                ...options,
                headers,
            });

            if (response.status === 401) {
                // Token expired or invalid
                localStorage.removeItem('a2z_token');
                localStorage.removeItem('a2z_user');
                if (!window.location.pathname.includes('login')) {
                    window.location.href = '/frontend/pages/login.html';
                }
                throw new Error('Session expired. Please login again.');
            }

            if (!response.ok) {
                const errorData = await response.json().catch(() => null);
                throw new Error(errorData?.message || `HTTP ${response.status}`);
            }

            // Handle empty responses
            const text = await response.text();
            return text ? JSON.parse(text) : null;
        } catch (error) {
            if (error.message === 'Failed to fetch') {
                throw new Error('Unable to connect to server. Please ensure the backend is running.');
            }
            throw error;
        }
    }

    static get(endpoint) {
        return this.request(endpoint, { method: 'GET' });
    }

    static post(endpoint, data) {
        return this.request(endpoint, {
            method: 'POST',
            body: JSON.stringify(data),
        });
    }

    static put(endpoint, data) {
        return this.request(endpoint, {
            method: 'PUT',
            body: JSON.stringify(data),
        });
    }

    static delete(endpoint) {
        return this.request(endpoint, { method: 'DELETE' });
    }
}

// ---- Auth API ----
const AuthAPI = {
    login: (data) => ApiService.post('/auth/login', data),
    register: (data) => ApiService.post('/auth/register', data),
};

// ---- Product API ----
const ProductAPI = {
    getAll: (page = 0, size = 12, sortBy = 'createdAt', sortDir = 'desc') =>
        ApiService.get(`/products?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`),
    getById: (id) => ApiService.get(`/products/${id}`),
    getByCategory: (catId, page = 0, size = 12) =>
        ApiService.get(`/products/category/${catId}?page=${page}&size=${size}`),
    search: (query, page = 0, size = 12) =>
        ApiService.get(`/products/search?q=${encodeURIComponent(query)}&page=${page}&size=${size}`),
    filter: (params) => {
        const qs = new URLSearchParams();
        Object.entries(params).forEach(([k, v]) => { if (v != null) qs.set(k, v); });
        return ApiService.get(`/products/filter?${qs.toString()}`);
    },
    getRelated: (id) => ApiService.get(`/products/${id}/related`),
    getTopRated: (limit = 8) => ApiService.get(`/products/top-rated?limit=${limit}`),
    getDeals: (limit = 8) => ApiService.get(`/products/deals?limit=${limit}`),
    getSuggestions: (q) => ApiService.get(`/products/suggestions?q=${encodeURIComponent(q)}`),
};

// ---- Category API ----
const CategoryAPI = {
    getAll: () => ApiService.get('/categories'),
};

// ---- Cart API ----
const CartAPI = {
    get: () => ApiService.get('/cart'),
    add: (productId, quantity = 1) => ApiService.post('/cart/add', { productId, quantity }),
    update: (itemId, quantity) => ApiService.put(`/cart/update/${itemId}?quantity=${quantity}`),
    remove: (itemId) => ApiService.delete(`/cart/remove/${itemId}`),
    saveForLater: (itemId) => ApiService.put(`/cart/save-for-later/${itemId}`),
    getCount: () => ApiService.get('/cart/count'),
};

// ---- Order API ----
const OrderAPI = {
    create: (data) => ApiService.post('/orders', data),
    getAll: (page = 0, size = 10) => ApiService.get(`/orders?page=${page}&size=${size}`),
    getById: (id) => ApiService.get(`/orders/${id}`),
    getItems: (id) => ApiService.get(`/orders/${id}/items`),
};

// ---- Review API ----
const ReviewAPI = {
    getByProduct: (productId) => ApiService.get(`/reviews/product/${productId}`),
    create: (data) => ApiService.post('/reviews', data),
};

// ---- User API ----
const UserAPI = {
    getProfile: () => ApiService.get('/user/profile'),
    updateProfile: (data) => ApiService.put('/user/profile', data),
    changePassword: (data) => ApiService.put('/user/change-password', data),
    getAddresses: () => ApiService.get('/user/addresses'),
    createAddress: (data) => ApiService.post('/user/addresses', data),
    updateAddress: (id, data) => ApiService.put(`/user/addresses/${id}`, data),
    deleteAddress: (id) => ApiService.delete(`/user/addresses/${id}`),
};

// ---- Admin API ----
const AdminAPI = {
    createProduct: (data) => ApiService.post('/admin/products', data),
    updateProduct: (id, data) => ApiService.put(`/admin/products/${id}`, data),
    deleteProduct: (id) => ApiService.delete(`/admin/products/${id}`),
    createCategory: (data) => ApiService.post('/admin/categories', data),
    deleteCategory: (id) => ApiService.delete(`/admin/categories/${id}`),
    getAllOrders: (page = 0, size = 20) => ApiService.get(`/admin/orders?page=${page}&size=${size}`),
    updateOrderStatus: (id, status) => ApiService.put(`/admin/orders/${id}/status`, { status }),
    getAllUsers: (page = 0, size = 20) => ApiService.get(`/admin/users?page=${page}&size=${size}`),
};
