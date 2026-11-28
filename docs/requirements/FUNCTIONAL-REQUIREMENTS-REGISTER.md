# Functional Requirements Register

**Baseline:** Bookstore Management System SRS supplied for CS304, Fall 2026. The SRS PDF is authoritative; this register is a quick reference and is not a replacement or scope amendment.

| ID | Requirement summary | SRS priority |
|---|---|---|
| FR-01 | Login using username and password | High |
| FR-02 | Restrict features by Admin or Staff role | High |
| FR-03 | Logout | Medium |
| FR-04 | Admin adds a product | High |
| FR-05 | Admin changes product details | Medium |
| FR-06 | Admin deletes a product | Medium |
| FR-07 | Search and view products | High |
| FR-08 | Display current stock | Medium |
| FR-09 | Show low-stock alerts | High |
| FR-10 | Make a sale | High |
| FR-11 | Add items to a sale | High |
| FR-12 | Calculate sale total automatically | High |
| FR-13 | Update stock after each sale | High |
| FR-14 | Create a receipt for each sale | High |
| FR-15 | Admin registers a school | Medium |
| FR-16 | Admin creates a school order | Medium |
| FR-17 | Generate a school-order quotation | Medium |
| FR-18 | Track school-order status | Medium |
| FR-19 | Admin adds a supplier | Medium |
| FR-20 | Admin creates a purchase order | Medium |
| FR-21 | Record goods received | Medium |
| FR-22 | Create sales reports | Medium |
| FR-23 | Create inventory reports | Medium |
| FR-24 | Admin manages user accounts | Medium |
| FR-25 | Back up application data | High |
| FR-26 | Restore from a backup | High |
| FR-27 | Print receipts and reports | Medium |

## Non-functional requirements

| ID | Requirement summary |
|---|---|
| NFR-01 | Screens, search and buttons respond within 3 seconds |
| NFR-02 | A sale completes from confirmation to receipt within 5 seconds |
| NFR-03 | Handle up to 200 sales per day without errors |
| NFR-04 | Totals, stock and reports are correct |
| NFR-05 | Confirm before deleting data |
| NFR-06 | Invalid/incomplete data is not saved |
| NFR-07 | Sales and orders are saved automatically |
| NFR-08 | Backup and restore do not lose data |
| NFR-09 | Core system works fully without internet |
| NFR-10 | Login required; passwords are hashed, never plaintext |
| NFR-11 | Each user accesses only role-permitted functions |
| NFR-12 | Important actions are logged with user and time |
| NFR-13 | Simple screens for users with basic computer skills |
| NFR-14 | Clear labels and success/error/confirmation guidance |

## Scope guardrails

The approved scope is a single local bookstore Windows desktop app, offline operation, SQLite persistence, Admin and Staff roles, cash POS, inventory, school orders/quotations, suppliers/purchase orders, reports, user management, backup/restore and printing. E-commerce, online payments, multi-branch management, AI forecasting and mobile apps are out of scope.

Sales History and a separate Purchase Orders navigation item appear in the delivered UI. See [Implementation Alignment](../design/IMPLEMENTATION-ALIGNMENT.md) and issue #300 for the formal scope/SDS decision required. Do not silently treat these implementation facts as original SRS requirements.
