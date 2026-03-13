/**
 * A2Z E-Commerce — Auth State Management
 */
const Auth = {
    getToken() {
        return localStorage.getItem('a2z_token');
    },

    getUser() {
        const data = localStorage.getItem('a2z_user');
        return data ? JSON.parse(data) : null;
    },

    isLoggedIn() {
        return !!this.getToken();
    },

    isAdmin() {
        const user = this.getUser();
        return user && user.role === 'ADMIN';
    },

    login(authResponse) {
        localStorage.setItem('a2z_token', authResponse.token);
        localStorage.setItem('a2z_user', JSON.stringify({
            id: authResponse.userId,
            name: authResponse.name,
            email: authResponse.email,
            role: authResponse.role,
        }));
    },

    logout() {
        localStorage.removeItem('a2z_token');
        localStorage.removeItem('a2z_user');
        window.location.href = '/frontend/pages/login.html';
    },

    requireAuth() {
        if (!this.isLoggedIn()) {
            window.location.href = '/frontend/pages/login.html';
            return false;
        }
        return true;
    },

    requireAdmin() {
        if (!this.isAdmin()) {
            window.location.href = '/frontend/index.html';
            return false;
        }
        return true;
    }
};
