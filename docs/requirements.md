# Requirements

## Master Data
- Add, edit, deactivate Products with name, category, brand, unit, GST rate, price
- Manage Categories, Brands, Suppliers, Units as lookup tables
- GST/tax rates configurable per product

## Purchase
- Record purchase from supplier (date, supplier, items, qty, rate, GST)
- Auto-update stock on purchase save
- Supplier ledger (what we owe)
- Purchase report by date range / supplier

## Sales & Billing
- Create invoice: select customer, add items, auto-calculate GST and total
- Print invoice (thermal or A4)
- Auto-reduce stock on sale save
- Customer management (name, phone, address)
- Profit = selling price − purchase price, tracked per sale

## Inventory
- View current stock quantity and value per product
- Low-stock alert when quantity falls below reorder level
- Stock adjustment with reason (damage, correction) — always logged

## Reports
- Daily and monthly sales summary
- Purchase summary
- Stock report (current value)
- Profit report
- Charts for visual summary

## System
- Login with username and password
- Roles: Admin, Manager, Billing, Inventory
- Backup database to file; restore from file
- Settings: shop name, address, GST number, currency symbol

## Engineering Rules
- All money values stored as `decimal`, never `float` or `double`
- All SQL queries parameterized — no string concatenation
- Stock changes only through purchase, sale, or adjustment records (audit trail)
- Input validation on every user-facing form
- Unit tests for GST calculation, totals, stock math, profit
