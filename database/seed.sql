-- ============================================================
-- A2Z E-Commerce Platform — Seed Data
-- ============================================================
-- Run AFTER schema.sql
-- Admin password: admin123 (BCrypt hash)
-- User  password: user123  (BCrypt hash)

-- ============================================================
-- USERS
-- ============================================================
INSERT INTO users (name, email, password, phone, role) VALUES
('Admin',       'admin@a2z.com',  'admin123', '9999999999', 'ADMIN'),
('Varun Kumar', 'varun@test.com', '$2a$10$hashedpasswordforuser123placeholder00000000000000000000', '9876543210', 'USER'),
('Priya Singh', 'priya@test.com', '$2a$10$hashedpasswordforuser123placeholder00000000000000000000', '9876543211', 'USER');

-- ============================================================
-- CATEGORIES
-- ============================================================
INSERT INTO categories (name, image_url) VALUES
('Electronics',       'https://via.placeholder.com/300x200?text=Electronics'),
('Books',             'https://via.placeholder.com/300x200?text=Books'),
('Clothing',          'https://via.placeholder.com/300x200?text=Clothing'),
('Home & Kitchen',    'https://via.placeholder.com/300x200?text=Home+Kitchen'),
('Sports & Outdoors', 'https://via.placeholder.com/300x200?text=Sports'),
('Beauty & Health',   'https://via.placeholder.com/300x200?text=Beauty'),
('Toys & Games',      'https://via.placeholder.com/300x200?text=Toys'),
('Grocery',           'https://via.placeholder.com/300x200?text=Grocery');

-- ============================================================
-- PRODUCTS
-- ============================================================
INSERT INTO products (name, description, price, mrp, stock, category_id, rating, review_count, image_url, brand) VALUES
-- Electronics
('Wireless Bluetooth Headphones',       'Premium noise-cancelling over-ear headphones with 30-hour battery life, deep bass, and comfortable memory foam ear cushions.', 2499.00, 4999.00, 150, 1, 4.3, 1247, 'https://via.placeholder.com/400x400?text=Headphones', 'SoundMax'),
('Smart Watch Pro',                     'Advanced smartwatch with heart rate monitor, GPS tracking, sleep analysis, and 7-day battery life. Water resistant up to 50m.', 3999.00, 7999.00, 80,  1, 4.5, 892,  'https://via.placeholder.com/400x400?text=SmartWatch', 'TechFit'),
('USB-C Fast Charger 65W',             'GaN charger with 3 ports, compatible with laptops, phones, and tablets. Ultra-compact design.', 1299.00, 2499.00, 300, 1, 4.6, 2341, 'https://via.placeholder.com/400x400?text=Charger', 'PowerUp'),
('Wireless Mouse Ergonomic',           'Ergonomic vertical mouse with adjustable DPI, silent clicks, and rechargeable battery.', 899.00, 1599.00, 200, 1, 4.2, 567, 'https://via.placeholder.com/400x400?text=Mouse', 'ClickPro'),
('Portable Bluetooth Speaker',         'Waterproof portable speaker with 360° sound, 20-hour playtime, and built-in microphone.', 1799.00, 3499.00, 120, 1, 4.4, 1893, 'https://via.placeholder.com/400x400?text=Speaker', 'SoundMax'),
-- Books
('The Art of Programming',             'A comprehensive guide to modern software development practices, design patterns, and clean code principles.', 599.00, 899.00, 500, 2, 4.7, 3421, 'https://via.placeholder.com/400x400?text=Programming+Book', 'TechPress'),
('Data Structures & Algorithms',       'Master DSA concepts with 500+ practice problems. Covers arrays, trees, graphs, dynamic programming.', 449.00, 699.00, 350, 2, 4.8, 5672, 'https://via.placeholder.com/400x400?text=DSA+Book', 'CodeBooks'),
('Machine Learning Essentials',        'From basics to advanced ML concepts. Includes hands-on projects with Python and TensorFlow.', 799.00, 1299.00, 200, 2, 4.5, 1234, 'https://via.placeholder.com/400x400?text=ML+Book', 'AIPress'),
-- Clothing
('Premium Cotton T-Shirt',             'Ultra-soft 100% organic cotton. Pre-shrunk, double-stitched seams. Available in 8 colors.', 499.00, 999.00, 1000, 3, 4.1, 4521, 'https://via.placeholder.com/400x400?text=T-Shirt', 'UrbanWear'),
('Slim Fit Denim Jeans',               'Stretchable slim-fit jeans with comfort waistband. Fade-resistant dark blue wash.', 1299.00, 2499.00, 400, 3, 4.3, 2876, 'https://via.placeholder.com/400x400?text=Jeans', 'DenimCo'),
('Running Shoes Lightweight',          'Breathable mesh upper with responsive cushioning. Perfect for daily runs and gym workouts.', 1999.00, 3999.00, 250, 3, 4.4, 1567, 'https://via.placeholder.com/400x400?text=Shoes', 'SwiftStep'),
-- Home & Kitchen
('Stainless Steel Water Bottle 1L',    'Double-wall vacuum insulated. Keeps drinks cold 24hrs / hot 12hrs. BPA-free leak-proof lid.', 699.00, 1299.00, 600, 4, 4.6, 3892, 'https://via.placeholder.com/400x400?text=Water+Bottle', 'HydroLife'),
('Non-Stick Cookware Set 5 Piece',     'PFOA-free non-stick coating. Includes fry pan, saucepan, kadhai, tawa, and dosa tawa.', 2499.00, 4999.00, 100, 4, 4.3, 1245, 'https://via.placeholder.com/400x400?text=Cookware', 'KitchenPro'),
('LED Desk Lamp with USB Charging',    'Adjustable brightness and color temperature. Built-in USB port. Touch controls.', 1199.00, 2199.00, 180, 4, 4.5, 876, 'https://via.placeholder.com/400x400?text=Desk+Lamp', 'BrightLife'),
-- Sports
('Yoga Mat Premium 6mm',               'Anti-slip textured surface with alignment lines. Includes carry strap. Eco-friendly TPE material.', 899.00, 1499.00, 300, 5, 4.4, 2134, 'https://via.placeholder.com/400x400?text=Yoga+Mat', 'FlexFit'),
('Resistance Bands Set',               '5 color-coded bands with different resistance levels. Includes door anchor, handles, and carry bag.', 599.00, 1199.00, 450, 5, 4.3, 1678, 'https://via.placeholder.com/400x400?text=Bands', 'PowerFlex'),
-- Beauty & Health
('Vitamin C Face Serum 30ml',          'Brightening serum with Hyaluronic Acid and Niacinamide. Reduces dark spots and fine lines.', 399.00, 799.00, 500, 6, 4.2, 5432, 'https://via.placeholder.com/400x400?text=Serum', 'GlowSkin'),
('Electric Toothbrush Sonic',          '5 brushing modes, 2-minute timer, waterproof IPX7. Includes 3 replacement heads.', 1499.00, 2999.00, 200, 6, 4.5, 1234, 'https://via.placeholder.com/400x400?text=Toothbrush', 'OralCare'),
-- Toys
('Building Blocks 500 Pieces',         'Compatible with major brands. Includes base plates, mini-figures, and idea booklet. Ages 6+.', 1299.00, 2499.00, 150, 7, 4.6, 2345, 'https://via.placeholder.com/400x400?text=Building+Blocks', 'BlockMaster'),
('Remote Control Car Off-Road',        '4WD high-speed RC car with rechargeable battery. Range up to 80m. Shockproof body.', 1799.00, 3499.00, 100, 7, 4.4, 987, 'https://via.placeholder.com/400x400?text=RC+Car', 'SpeedKing');

-- ============================================================
-- ADDRESSES (for test users)
-- ============================================================
INSERT INTO addresses (user_id, full_name, phone, address_line, city, state, pincode, is_default) VALUES
(2, 'Varun Kumar',  '9876543210', '42, MG Road, Sector 15', 'Bangalore', 'Karnataka', '560001', TRUE),
(2, 'Varun Kumar',  '9876543210', '123, HSR Layout',       'Bangalore', 'Karnataka', '560102', FALSE),
(3, 'Priya Singh',  '9876543211', '78, Connaught Place',   'New Delhi', 'Delhi',     '110001', TRUE);

-- ============================================================
-- REVIEWS (sample)
-- ============================================================
INSERT INTO reviews (user_id, product_id, rating, comment) VALUES
(2, 1, 5, 'Amazing sound quality! The noise cancellation is top-notch. Battery lasts forever.'),
(3, 1, 4, 'Good headphones for the price. Comfortable for long use but bass could be deeper.'),
(2, 6, 5, 'Best programming book I have read. Clear explanations with real-world examples.'),
(3, 9, 4, 'Very comfortable cotton. Fits well after wash too. Good value for money.'),
(2, 12, 5, 'Keeps water ice cold for 24 hours as promised. Highly recommend!');
