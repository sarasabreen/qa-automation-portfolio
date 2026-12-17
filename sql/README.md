# SQL for QA — Practice Queries

Practice dataset and QA-focused SQL queries for data validation, defect investigation and reporting (MySQL syntax).

| File | Purpose |
|---|---|
| `schema.sql` | Sample e-commerce schema and seed data (customers, products, orders, order_items) |
| `queries.sql` | 10 QA queries with comments explaining what each validates |

## Example checks
- Customers with no orders (orphan/engagement checks)
- Duplicate customer emails (data uniqueness)
- Orders with totals that don't match the sum of line items (data integrity)
- Products never ordered (catalogue checks)
- Top customers by revenue and monthly sales reporting
- Window functions for ranking customers by spend

> Practice project — schema and data are synthetic.
