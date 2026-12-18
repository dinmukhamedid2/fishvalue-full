INSERT INTO roles (name, description) VALUES
    ('ADMIN', 'Администратор платформы'),
    ('SUPPLIER', 'Поставщик рыбной продукции'),
    ('BUYER', 'Оптовый покупатель'),
    ('LOGISTICS_MANAGER', 'Менеджер логистики и доставки')
ON CONFLICT (name) DO NOTHING;

INSERT INTO categories (name, description) VALUES
    ('Живая рыба', 'Свежая живая рыба в спецконтейнерах'),
    ('Мороженая рыба', 'Рыба глубокой шоковой заморозки'),
    ('Охлаждённая рыба', 'Охлаждённая продукция при 0..+2 °C'),
    ('Филе рыбы', 'Очищенное филе без костей'),
    ('Морепродукты', 'Креветки, кальмары, мидии и др.')
ON CONFLICT (name) DO NOTHING;

-- Demo users (password for all: FishValue123!)
INSERT INTO users (email, password_hash, full_name, phone, role_id)
SELECT 'admin@fishvalue.kz', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Асет Нурланов', '+77010000001', r.id
FROM roles r WHERE r.name = 'ADMIN' ON CONFLICT (email) DO NOTHING;

INSERT INTO users (email, password_hash, full_name, phone, role_id)
SELECT 'supplier1@fishvalue.kz', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Марат Сериков', '+77010000002', r.id
FROM roles r WHERE r.name = 'SUPPLIER' ON CONFLICT (email) DO NOTHING;

INSERT INTO users (email, password_hash, full_name, phone, role_id)
SELECT 'supplier2@fishvalue.kz', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ерлан Жумабаев', '+77010000005', r.id
FROM roles r WHERE r.name = 'SUPPLIER' ON CONFLICT (email) DO NOTHING;

INSERT INTO users (email, password_hash, full_name, phone, role_id)
SELECT 'buyer@fishvalue.kz', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Дана Каримова', '+77010000003', r.id
FROM roles r WHERE r.name = 'BUYER' ON CONFLICT (email) DO NOTHING;

INSERT INTO users (email, password_hash, full_name, phone, role_id)
SELECT 'logistics@fishvalue.kz', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Тимур Омаров', '+77010000004', r.id
FROM roles r WHERE r.name = 'LOGISTICS_MANAGER' ON CONFLICT (email) DO NOTHING;

INSERT INTO suppliers (user_id, company_name, city, address, rating, is_verified)
SELECT u.id, 'УралРыбПром', 'Уральск', 'ул. Шолохова, 45', 4.85, TRUE
FROM users u WHERE u.email = 'supplier1@fishvalue.kz' ON CONFLICT (user_id) DO NOTHING;

INSERT INTO suppliers (user_id, company_name, city, address, rating, is_verified)
SELECT u.id, 'КаспийФлот', 'Атырау', 'пр. Азаттык, 12', 4.70, TRUE
FROM users u WHERE u.email = 'supplier2@fishvalue.kz' ON CONFLICT (user_id) DO NOTHING;

INSERT INTO buyers (user_id, company_name, city, delivery_address)
SELECT u.id, 'КаспийМаркет ТОО', 'Атырау', 'пр. Сатпаева, 18'
FROM users u WHERE u.email = 'buyer@fishvalue.kz' ON CONFLICT (user_id) DO NOTHING;

INSERT INTO warehouses (supplier_id, name, city, address, capacity_kg)
SELECT s.id, 'Холодильный склад №1', 'Уральск', 'Промзона, 12', 25000.00
FROM suppliers s WHERE s.company_name = 'УралРыбПром'
AND NOT EXISTS (SELECT 1 FROM warehouses w WHERE w.name = 'Холодильный склад №1');

INSERT INTO warehouses (supplier_id, name, city, address, capacity_kg)
SELECT s.id, 'Портовый терминал №2', 'Атырау', 'Портовая, 5', 30000.00
FROM suppliers s WHERE s.company_name = 'КаспийФлот'
AND NOT EXISTS (SELECT 1 FROM warehouses w WHERE w.name = 'Портовый терминал №2');

INSERT INTO products (supplier_id, category_id, name, fish_species, price_per_kg, storage_condition, description, image_url, is_active)
SELECT s.id, c.id, 'Судак отборный', 'Sander lucioperca', 1850.00, '0..+2 °C', 'Свежий уральский судак', '/images/sudak.jpg', TRUE
FROM suppliers s, categories c WHERE s.company_name = 'УралРыбПром' AND c.name = 'Охлаждённая рыба'
AND NOT EXISTS (SELECT 1 FROM products p WHERE p.name = 'Судак отборный' AND p.supplier_id = s.id);

INSERT INTO products (supplier_id, category_id, name, fish_species, price_per_kg, storage_condition, description, image_url, is_active)
SELECT s.id, c.id, 'Осётр каспийский', 'Acipenser gueldenstaedtii', 5400.00, 'Живая / аэрация', 'Живой осётр для ресторанов и сетей', '/images/sturgeon.jpg', TRUE
FROM suppliers s, categories c WHERE s.company_name = 'КаспийФлот' AND c.name = 'Живая рыба'
AND NOT EXISTS (SELECT 1 FROM products p WHERE p.name = 'Осётр каспийский' AND p.supplier_id = s.id);

INSERT INTO products (supplier_id, category_id, name, fish_species, price_per_kg, storage_condition, description, image_url, is_active)
SELECT s.id, c.id, 'Филе лосося', 'Salmo salar', 4900.00, '-18 °C', 'Филе без костей, вакуум', '/images/salmon.jpg', TRUE
FROM suppliers s, categories c WHERE s.company_name = 'УралРыбПром' AND c.name = 'Филе рыбы'
AND NOT EXISTS (SELECT 1 FROM products p WHERE p.name = 'Филе лосося' AND p.supplier_id = s.id);

INSERT INTO inventory (warehouse_id, product_id, quantity_kg, min_threshold_kg)
SELECT w.id, p.id, 1400.00, 200.00
FROM warehouses w, products p WHERE w.name = 'Холодильный склад №1' AND p.name = 'Судак отборный'
ON CONFLICT (warehouse_id, product_id) DO NOTHING;

INSERT INTO inventory (warehouse_id, product_id, quantity_kg, min_threshold_kg)
SELECT w.id, p.id, 850.00, 150.00
FROM warehouses w, products p WHERE w.name = 'Портовый терминал №2' AND p.name = 'Осётр каспийский'
ON CONFLICT (warehouse_id, product_id) DO NOTHING;

INSERT INTO inventory (warehouse_id, product_id, quantity_kg, min_threshold_kg)
SELECT w.id, p.id, 45.00, 100.00
FROM warehouses w, products p WHERE w.name = 'Холодильный склад №1' AND p.name = 'Филе лосося'
ON CONFLICT (warehouse_id, product_id) DO NOTHING;

INSERT INTO orders (order_number, buyer_id, supplier_id, status, total_amount_kzt)
SELECT 'FV-2026-0001', b.id, s.id, 'DELIVERED', 370000.00
FROM buyers b, suppliers s WHERE b.company_name = 'КаспийМаркет ТОО' AND s.company_name = 'УралРыбПром'
ON CONFLICT (order_number) DO NOTHING;

INSERT INTO order_items (order_id, product_id, quantity_kg, unit_price_kzt, line_total_kzt)
SELECT o.id, p.id, 200.00, 1850.00, 370000.00
FROM orders o, products p WHERE o.order_number = 'FV-2026-0001' AND p.name = 'Судак отборный'
AND NOT EXISTS (SELECT 1 FROM order_items oi WHERE oi.order_id = o.id);

INSERT INTO deliveries (order_id, delivery_address, delivery_cost_kzt, estimated_hours, status)
SELECT o.id, 'Атырау, пр. Сатпаева, 18', 28000.00, 12, 'DELIVERED'
FROM orders o WHERE o.order_number = 'FV-2026-0001'
ON CONFLICT (order_id) DO NOTHING;
