# SRS actor-to-use-case traceability

## 1. Actor boundary

| Actor | SRS boundary | Application access |
|---|---|---|
| Admin | Store owner / manager | Authenticated user; all Admin use cases |
| Staff | Counter worker | Authenticated user; login/logout, product search/view, process sale and generate receipt |
| School | External bulk buyer | Does not log in; receives school-order/quotation outputs |
| Supplier | External supplier | Does not log in; receives purchase-order output |
| Walk-in Customer | External counter customer | Does not log in; receives a sale receipt |

## 2. Exact use-case associations from SRS

| UC ID | Use case | SRS actor(s) | Related FRs |
|---|---|---|---|
| UC-01 | User Login | Admin, Staff | FR-01, FR-02 |
| UC-02 | User Logout | Admin, Staff | FR-03 |
| UC-03 | Add Product | Admin | FR-04 |
| UC-04 | Update Product | Admin | FR-05 |
| UC-05 | Delete Product | Admin | FR-06 |
| UC-06 | Search/View Product | Admin, Staff | FR-07, FR-08, FR-09 |
| UC-07 | Process Sale | Staff, Admin | FR-10, FR-11, FR-12, FR-13 |
| UC-08 | Generate Receipt | Staff, Admin | FR-14, FR-27 |
| UC-09 | Register School | Admin | FR-15 |
| UC-10 | Create School Order | Admin | FR-16, FR-18 |
| UC-11 | Generate Quotation | Admin | FR-17 |
| UC-12 | Add Supplier | Admin | FR-19 |
| UC-13 | Create Purchase Order | Admin | FR-20 |
| UC-14 | Record Goods Received | Admin | FR-21 |
| UC-15 | Generate Reports | Admin | FR-22, FR-23, FR-27 |
| UC-16 | Manage Users | Admin | FR-24 |
| UC-17 | Backup Data | Admin | FR-25 |
| UC-18 | Restore Data | Admin | FR-26 |

## 3. Actor-to-requirement checks

| SRS reference | Permission | Diagram check |
|---|---|---|
| FR-01 to FR-03 | Admin and Staff | Both may log in and log out. |
| FR-04 | Admin only | Staff is not connected to Add Product. |
| FR-05 | Admin only | Staff is not connected to Update Product. |
| FR-06 | Admin only | Staff is not connected to Delete Product. |
| FR-07 to FR-09 | Admin and Staff | Both may search/view products and stock. |
| FR-10 to FR-14 | Admin and Staff | Both may process a cash sale and generate its receipt. |
| FR-15 to FR-27 | Admin in the SRS use-case table | No Staff association is drawn to school/supplier administration, purchase, reports, user management, backup or restore. |

## 4. Diagram review status - 29 November 2026

The actor table above follows the written actor/use-case list in the submitted SRS. It records the intended permission rules:

- Admin is connected to all 18 use cases.
- Staff is connected to login, logout, product search/view, process sale and generate receipt.
- School, Supplier and Walk-in Customer are outside the login boundary. They receive outputs; they do not sign in to BMS.

The existing SRS PDF diagram on page 8 has crowded crossing lines around Admin-only product actions. The editable diagram source in the repository is a proposed clearer version, but the source has not been inserted into a re-exported, independently reviewed SRS PDF.

Issue #293 was closed as **not planned**. That administrative status does not mean the PDF diagram was corrected. Keep this limitation visible until the reviewed diagram replaces page 8 in the canonical SRS PDF.
