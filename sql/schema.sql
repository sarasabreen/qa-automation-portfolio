-- Synthetic QA practice schema (MySQL 8+)
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
  customer_id   INT PRIMARY KEY AUTO_INCREMENT,
  full_name     VARCHAR(100) NOT NULL,
  email         VARCHAR(150) NOT NULL,
  city          VARCHAR(80),
  created_at    DATE NOT NULL
);

CREATE TABLE products (
  product_id    INT PRIMARY KEY AUTO_INCREMENT,
  product_name  VARCHAR(120) NOT NULL,
  category      VARCHAR(60),
  price         DECIMAL(10,2) NOT NULL,
  is_active     TINYINT(1) DEFAULT 1
);

CREATE TABLE orders (
  order_id      INT PRIMARY KEY AUTO_INCREMENT,
  customer_id   INT NOT NULL,
  order_date    DATE NOT NULL,
  status        VARCHAR(20) NOT NULL, -- PLACED, SHIPPED, DELIVERED, CANCELLED
  total_amount  DECIMAL(10,2) NOT NULL,
  CONSTRAINT fk_orders_customer FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
  order_item_id INT PRIMARY KEY AUTO_INCREMENT,
  order_id      INT NOT NULL,
  product_id    INT NOT NULL,
  quantity      INT NOT NULL,
  unit_price    DECIMAL(10,2) NOT NULL,
  CONSTRAINT fk_items_order FOREIGN KEY (order_id) REFERENCES orders(order_id),
  CONSTRAINT fk_items_product FOREIGN KEY (product_id) REFERENCES products(product_id)
);

INSERT INTO customers (full_name, email, city, created_at) VALUES
('Sara Test', 'sara.test@example.com', 'Berlin', '2025-01-10'),
('Alex Demo', 'alex.demo@example.com', 'Hamburg', '2025-02-15'),
('Priya Sample', 'priya.sample@example.com', 'Munich', '2025-03-01'),
('No Order User', 'no.orders@example.com', 'Berlin', '2025-04-20'),
('Duplicate One', 'duplicate@example.com', 'Cologne', '2025-05-05'),
('Duplicate Two', 'duplicate@example.com', 'Cologne', '2025-05-06');

INSERT INTO products (product_name, category, price, is_active) VALUES
('QA T-Shirt', 'Merch', 19.99, 1),
('Testing Mug', 'Merch', 9.50, 1),
('Automation Hoodie', 'Merch', 49.90, 1),
('Discontinued Cap', 'Merch', 12.00, 0);

INSERT INTO orders (customer_id, order_date, status, total_amount) VALUES
(1, '2025-06-01', 'DELIVERED', 39.98),
(1, '2025-06-15', 'DELIVERED', 49.90),
(2, '2025-06-20', 'SHIPPED',   9.50),
(3, '2025-07-01', 'CANCELLED', 19.99),
(2, '2025-07-11', 'DELIVERED', 50.00); -- deliberately inconsistent total for practice

INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES
(1, 1, 2, 19.99),
(2, 3, 1, 49.90),
(3, 2, 1, 9.50),
(4, 1, 1, 19.99),
(5, 3, 1, 49.90);
