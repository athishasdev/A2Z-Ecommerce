/**
 * A2Z E-Commerce — Footer Component
 */
function renderFooter() {
    const footerHTML = `
    <footer class="footer">
        <button class="footer-back-top" onclick="window.scrollTo({top:0,behavior:'smooth'})">
            Back to top
        </button>
        <div class="footer-main">
            <div class="footer-column">
                <h3>Get to Know Us</h3>
                <a href="#">About A2Z</a>
                <a href="#">Careers</a>
                <a href="#">Press Releases</a>
                <a href="#">A2Z Science</a>
            </div>
            <div class="footer-column">
                <h3>Connect with Us</h3>
                <a href="#">Facebook</a>
                <a href="#">Twitter</a>
                <a href="#">Instagram</a>
            </div>
            <div class="footer-column">
                <h3>Make Money with Us</h3>
                <a href="#">Sell on A2Z</a>
                <a href="#">Become an Affiliate</a>
                <a href="#">Advertise Your Products</a>
            </div>
            <div class="footer-column">
                <h3>Let Us Help You</h3>
                <a href="#">Your Account</a>
                <a href="#">Returns Centre</a>
                <a href="#">100% Purchase Protection</a>
                <a href="#">Help</a>
            </div>
        </div>
        <div class="footer-bottom">
            <div class="footer-logo">A2Z</div>
            <p>© 2024-2026 A2Z.in — All Rights Reserved</p>
        </div>
    </footer>`;
    document.body.insertAdjacentHTML('beforeend', footerHTML);
}
