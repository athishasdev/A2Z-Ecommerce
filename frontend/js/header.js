/**
 * A2Z E-Commerce — Dynamic Header Component
 * Renders the Amazon-style header with search, cart count, and user menu.
 */
function renderHeader() {
    const user = Auth.getUser();
    const isLoggedIn = Auth.isLoggedIn();
    const headerHTML = `
    <header class="header">
        <div class="header-main">
            <a href="/frontend/index.html" class="header-logo">
                <div>
                    <div class="logo-text">A2Z</div>
                    <div class="logo-tagline">.in</div>
                </div>
            </a>
            <button class="header-location" id="location-btn">
                <div>
                    <div class="location-label">Deliver to</div>
                    <div class="location-value">📍 India</div>
                </div>
            </button>
            <div class="header-search" id="search-bar">
                <select id="search-category" aria-label="Search category">
                    <option value="">All</option>
                </select>
                <input type="text" id="search-input" placeholder="Search A2Z.in" autocomplete="off" aria-label="Search">
                <button id="search-btn" aria-label="Search">
                    <svg viewBox="0 0 24 24"><path d="M15.5 14h-.79l-.28-.27A6.471 6.471 0 0016 9.5 6.5 6.5 0 109.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z"/></svg>
                </button>
                <div class="search-suggestions" id="search-suggestions"></div>
            </div>
            <div class="header-nav">
                <a href="${isLoggedIn ? '/frontend/pages/profile.html' : '/frontend/pages/login.html'}" class="header-nav-item" id="account-btn">
                    <span class="nav-label">Hello, ${isLoggedIn ? user.name.split(' ')[0] : 'Sign in'}</span>
                    <span class="nav-value">Account & Lists</span>
                </a>
                <a href="${isLoggedIn ? '/frontend/pages/orders.html' : '/frontend/pages/login.html'}" class="header-nav-item">
                    <span class="nav-label">Returns</span>
                    <span class="nav-value">& Orders</span>
                </a>
                <a href="/frontend/pages/cart.html" class="header-cart" id="header-cart">
                    <span class="cart-count" id="cart-count">0</span>
                    <svg viewBox="0 0 24 24"><path d="M7 18c-1.1 0-1.99.9-1.99 2S5.9 22 7 22s2-.9 2-2-.9-2-2-2zM1 2v2h2l3.6 7.59-1.35 2.45c-.16.28-.25.61-.25.96 0 1.1.9 2 2 2h12v-2H7.42c-.14 0-.25-.11-.25-.25l.03-.12.9-1.63h7.45c.75 0 1.41-.41 1.75-1.03l3.58-6.49c.08-.14.12-.31.12-.48 0-.55-.45-1-1-1H5.21l-.94-2H1zm16 16c-1.1 0-1.99.9-1.99 2s.89 2 1.99 2 2-.9 2-2-.9-2-2-2z"/></svg>
                    <span class="cart-text">Cart</span>
                </a>
            </div>
        </div>
        <nav class="header-subnav">
            <div class="header-subnav-inner" id="subnav-categories">
                <a href="/frontend/pages/products.html" class="subnav-item">☰ All</a>
                <a href="/frontend/pages/products.html?category=1" class="subnav-item">Electronics</a>
                <a href="/frontend/pages/products.html?category=2" class="subnav-item">Books</a>
                <a href="/frontend/pages/products.html?category=3" class="subnav-item">Clothing</a>
                <a href="/frontend/pages/products.html?category=4" class="subnav-item">Home & Kitchen</a>
                <a href="/frontend/pages/products.html?category=5" class="subnav-item">Sports</a>
                <a href="/frontend/pages/products.html?category=6" class="subnav-item">Beauty</a>
                <a href="/frontend/pages/products.html?category=7" class="subnav-item">Toys</a>
                ${isLoggedIn && user.role === 'ADMIN' ? '<a href="/frontend/pages/admin.html" class="subnav-item" style="color:var(--color-accent)">⚙ Admin</a>' : ''}
                ${isLoggedIn ? '<a href="javascript:void(0)" class="subnav-item" onclick="Auth.logout()">Sign Out</a>' : ''}
            </div>
        </nav>
    </header>`;

    document.body.insertAdjacentHTML('afterbegin', headerHTML);
    setupSearch();
    updateCartCount();
}

/** Setup search with autocomplete */
function setupSearch() {
    const input = document.getElementById('search-input');
    const suggestions = document.getElementById('search-suggestions');
    if (!input) return;

    input.addEventListener('input', Utils.debounce(async (e) => {
        const q = e.target.value.trim();
        if (q.length < 2) { suggestions.classList.remove('active'); return; }
        try {
            const results = await ProductAPI.getSuggestions(q);
            if (results.length > 0) {
                suggestions.innerHTML = results.map(name =>
                    `<div class="search-suggestion-item" onclick="performSearch('${name.replace(/'/g, "\\'")}')">${name}</div>`
                ).join('');
                suggestions.classList.add('active');
            } else {
                suggestions.classList.remove('active');
            }
        } catch { suggestions.classList.remove('active'); }
    }, 250));

    input.addEventListener('keydown', (e) => {
        if (e.key === 'Enter') {
            suggestions.classList.remove('active');
            performSearch(input.value);
        }
    });

    document.getElementById('search-btn').addEventListener('click', () => {
        suggestions.classList.remove('active');
        performSearch(input.value);
    });

    document.addEventListener('click', (e) => {
        if (!e.target.closest('#search-bar')) suggestions.classList.remove('active');
    });
}

function performSearch(query) {
    if (query.trim()) {
        window.location.href = `/frontend/pages/products.html?search=${encodeURIComponent(query.trim())}`;
    }
}

/** Update cart count in header */
async function updateCartCount() {
    if (!Auth.isLoggedIn()) return;
    try {
        const data = await CartAPI.getCount();
        const el = document.getElementById('cart-count');
        if (el) el.textContent = data.count || 0;
    } catch { /* silently fail */ }
}
