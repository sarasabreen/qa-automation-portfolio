-- =========================================================
-- Q1. Customers who have never placed an order
-- QA use: orphan / engagement check
-- =========================================================
SELECT c.customer_id, c.full_name, c.email
FROM customers c
LEFT JOIN orders o ON o.customer_id = c.customer_id
WHERE o.order_id IS NULL;

-- =========================================================
-- Q2. Duplicate customer emails (data uniqueness defect)
-- =========================================================
SELECT email, COUNT(*) AS occurrences
FROM customers
GROUP BY email
HAVING COUNT(*) > 1;

-- =========================================================
-- Q3. Orders whose total_amount does not match the sum of line items
-- QA use: data integrity / calculation defect
-- =========================================================
SELECT o.order_id,
       o.total_amount,
       SUM(oi.quantity * oi.unit_price) AS calculated_total
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY o.order_id, o.total_amount
HAVING o.total_amount <> SUM(oi.quantity * oi.unit_price);

-- =========================================================
-- Q4. Orders with no line items (incomplete order records)
-- =========================================================
SELECT o.order_id, o.customer_id, o.order_date, o.status
FROM orders o
LEFT JOIN order_items oi ON oi.order_id = o.order_id
WHERE oi.order_item_id IS NULL;

-- =========================================================
-- Q5. Products that have never been ordered
-- =========================================================
SELECT p.product_id, p.product_name, p.is_active
FROM products p
LEFT JOIN order_items oi ON oi.product_id = p.product_id
WHERE oi.order_item_id IS NULL;

-- =========================================================
-- Q6. Orders above the average order value
-- =========================================================
SELECT order_id, customer_id, order_date, total_amount
FROM orders
WHERE total_amount > (SELECT AVG(total_amount) FROM orders);

-- =========================================================
-- Q7. Monthly order count and revenue (reporting check)
-- =========================================================
SELECT DATE_FORMAT(order_date, '%Y-%m') AS month,
       COUNT(*) AS orders_count,
       SUM(total_amount) AS revenue
FROM orders
WHERE status <> 'CANCELLED'
GROUP BY DATE_FORMAT(order_date, '%Y-%m')
ORDER BY month;

-- =========================================================
-- Q8. Top 3 customers by total spend (excluding cancelled orders)
-- =========================================================
SELECT c.customer_id, c.full_name, SUM(o.total_amount) AS total_spend
FROM customers c
JOIN orders o ON o.customer_id = c.customer_id
WHERE o.status <> 'CANCELLED'
GROUP BY c.customer_id, c.full_name
ORDER BY total_spend DESC
LIMIT 3;

-- =========================================================
-- Q9. Rank customers by spend using a window function
-- =========================================================
SELECT c.full_name,
       SUM(o.total_amount) AS total_spend,
       RANK() OVER (ORDER BY SUM(o.total_amount) DESC) AS spend_rank
FROM customers c
JOIN orders o ON o.customer_id = c.customer_id
WHERE o.status <> 'CANCELLED'
GROUP BY c.full_name;

-- =========================================================
-- Q10. Data validation: unexpected status values or negative amounts
-- =========================================================
SELECT order_id, status, total_amount
FROM orders
WHERE total_amount < 0
   OR status NOT IN ('PLACED', 'SHIPPED', 'DELIVERED', 'CANCELLED');
