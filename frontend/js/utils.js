/**
 * A2Z E-Commerce — Utility Functions
 */
const Utils = {
    /** Format price as ₹X,XXX.XX */
    formatPrice(price) {
        return '₹' + Number(price).toLocaleString('en-IN', {
            minimumFractionDigits: 0,
            maximumFractionDigits: 2,
        });
    },

    /** Calculate discount percentage */
    calcDiscount(price, mrp) {
        if (!mrp || mrp <= price) return 0;
        return Math.round(((mrp - price) / mrp) * 100);
    },

    /** Generate star rating HTML */
    starsHTML(rating, size = 14) {
        let html = '<div class="stars">';
        for (let i = 1; i <= 5; i++) {
            const fill = i <= Math.round(rating) ? 'var(--star-color)' : 'var(--star-empty)';
            html += `<svg class="star${i > Math.round(rating) ? ' empty' : ''}" width="${size}" height="${size}" viewBox="0 0 24 24">
                <path fill="${fill}" d="M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"/>
            </svg>`;
        }
        html += '</div>';
        return html;
    },

    /** Create product card HTML */
    productCardHTML(product) {
        const discount = this.calcDiscount(product.price, product.mrp);
        return `
            <a href="/frontend/pages/product.html?id=${product.id}" class="product-card" id="product-${product.id}">
                <div class="product-card-image">
                    ${discount > 0 ? `<span class="product-card-badge">${discount}% off</span>` : ''}
                    <img src="${product.imageUrl || 'https://via.placeholder.com/400x400?text=Product'}" alt="${product.name}" loading="lazy">
                </div>
                <div class="product-card-body">
                    ${product.brand ? `<div class="product-card-brand">${product.brand}</div>` : ''}
                    <div class="product-card-title">${product.name}</div>
                    <div class="product-card-rating">
                        ${this.starsHTML(product.rating)}
                        <span class="rating-count">${product.reviewCount ? product.reviewCount.toLocaleString() : '0'}</span>
                    </div>
                    <div class="product-card-price">
                        <span class="price-current"><span class="price-symbol">₹</span>${Number(product.price).toLocaleString('en-IN')}</span>
                        ${product.mrp && product.mrp > product.price ? `<span class="price-original">₹${Number(product.mrp).toLocaleString('en-IN')}</span>` : ''}
                        ${discount > 0 ? `<span class="price-discount">(${discount}% off)</span>` : ''}
                    </div>
                </div>
            </a>`;
    },

    /** Show toast notification */
    showToast(message, type = 'success') {
        let container = document.querySelector('.toast-container');
        if (!container) {
            container = document.createElement('div');
            container.className = 'toast-container';
            document.body.appendChild(container);
        }
        const toast = document.createElement('div');
        toast.className = `toast ${type}`;
        toast.textContent = message;
        container.appendChild(toast);
        setTimeout(() => toast.remove(), 3000);
    },

    /** Show loading spinner */
    showLoading(container) {
        container.innerHTML = '<div class="loading-overlay"><div class="spinner"></div></div>';
    },

    /** Format date */
    formatDate(dateStr) {
        return new Date(dateStr).toLocaleDateString('en-IN', {
            year: 'numeric', month: 'short', day: 'numeric'
        });
    },

    /** Get URL parameter */
    getParam(name) {
        return new URLSearchParams(window.location.search).get(name);
    },

    /** Debounce function */
    debounce(fn, delay = 300) {
        let timer;
        return (...args) => {
            clearTimeout(timer);
            timer = setTimeout(() => fn(...args), delay);
        };
    },

    /** Skeleton loading cards */
    skeletonCards(count = 8) {
        let html = '';
        for (let i = 0; i < count; i++) {
            html += `<div class="product-card">
                <div class="product-card-image"><div class="skeleton" style="width:100%;height:100%"></div></div>
                <div class="product-card-body">
                    <div class="skeleton" style="height:14px;width:60%;margin-bottom:8px"></div>
                    <div class="skeleton" style="height:14px;width:90%;margin-bottom:8px"></div>
                    <div class="skeleton" style="height:14px;width:40%"></div>
                </div>
            </div>`;
        }
        return html;
    },

    /** Pagination HTML */
    paginationHTML(currentPage, totalPages) {
        if (totalPages <= 1) return '';
        let html = '<div class="pagination">';
        html += `<button ${currentPage === 0 ? 'disabled' : ''} onclick="changePage(${currentPage - 1})">← Previous</button>`;
        const start = Math.max(0, currentPage - 2);
        const end = Math.min(totalPages - 1, currentPage + 2);
        if (start > 0) html += `<button onclick="changePage(0)">1</button>`;
        if (start > 1) html += `<span style="padding:0 8px">...</span>`;
        for (let i = start; i <= end; i++) {
            html += `<button class="${i === currentPage ? 'active' : ''}" onclick="changePage(${i})">${i + 1}</button>`;
        }
        if (end < totalPages - 2) html += `<span style="padding:0 8px">...</span>`;
        if (end < totalPages - 1) html += `<button onclick="changePage(${totalPages - 1})">${totalPages}</button>`;
        html += `<button ${currentPage >= totalPages - 1 ? 'disabled' : ''} onclick="changePage(${currentPage + 1})">Next →</button>`;
        html += '</div>';
        return html;
    }
};
