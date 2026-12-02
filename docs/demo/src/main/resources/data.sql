MERGE INTO categories (id, name, slug, description) KEY(slug) VALUES
    (1, 'Electronics', 'electronics', 'Audio gear, keyboards, monitors, and everyday tech.'),
    (2, 'Apparel', 'apparel', 'Minimalist everyday clothing and accessories.'),
    (3, 'Home & Desk', 'home-desk', 'Ergonomic desk essentials, lighting, and ceramics.'),
    (4, 'Books', 'books', 'Software engineering, design, and architecture books.');

ALTER TABLE categories ALTER COLUMN id RESTART WITH 5;

MERGE INTO products (id, category_id, name, sku, description, price, stock_quantity, image_url, active, created_at) KEY(sku) VALUES
    (1, 1, 'Studio Wireless Headphones', 'ELC-1001', 'Active noise-cancelling over-ear headphones with 40-hour battery life and spatial audio.', 199.99, 25, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP),
    (2, 1, 'Mechanical Tactile Keyboard', 'ELC-1002', 'Compact 75% hot-swappable aluminum mechanical keyboard with PBT keycaps.', 149.00, 18, 'https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP),
    (3, 2, 'Heavyweight Organic Hoodie', 'APP-2001', '420gsm combed organic cotton fleece hoodie with a relaxed modern fit.', 78.50, 40, 'https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP),
    (4, 2, 'Everyday Canvas Tote', 'APP-2002', 'Durable 16oz waxed cotton canvas tote bag with padded 16-inch laptop sleeve.', 45.00, 32, 'https://images.unsplash.com/photo-1544816155-12df9643f363?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP),
    (5, 3, 'Architectural Desk Lamp', 'HOM-3001', 'Dimmable warm-to-cool LED task lamp crafted from anodized aluminum.', 89.00, 15, 'https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP),
    (6, 3, 'Matte Ceramic Pour-Over Set', 'HOM-3002', 'Hand-glazed stoneware dripper and carafe engineered for clean extraction.', 54.00, 22, 'https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP),
    (7, 4, 'Designing Data-Intensive Systems', 'BOK-4001', 'Comprehensive guide to scalable, reliable, and maintainable distributed architectures.', 49.95, 50, 'https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP),
    (8, 4, 'Grid Systems in Graphic Design', 'BOK-4002', 'Classic visual communication manual covering typographic grids and layout harmony.', 42.00, 12, 'https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=800&q=80', TRUE, CURRENT_TIMESTAMP);

ALTER TABLE products ALTER COLUMN id RESTART WITH 9;
