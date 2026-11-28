# SRS actor-to-use-case traceability

**Source:** submitted Bookstore Management System SRS, §1.4 (Users), §2 (Functional Requirements), and §4.2 (Use Case List).  
**Corrected diagram source:** [USE-CASE-ACTOR-DIAGRAM.mmd](USE-CASE-ACTOR-DIAGRAM.mmd).

This review reproduces the actor list in SRS §4.2 instead of inferring use-case access from the screen menu.

## 1. Actor boundary

| Actor | SRS boundary | Application access |
|---|---|---|
| Admin | Store owner / manager | Authenticated user; all Admin use cases |
| Staff | Counter worker | Authenticated user; login/logout, product search/view, process sale and generate receipt |
| School | External bulk buyer | Does not log in; receives school-order/quotation outputs |
| Supplier | External supplier | Does not log in; receives purchase-order output |
| Walk-in Customer | External counter customer | Does not log in; receives a sale receipt |

## 2. Exact use-case associations from SRS §4.2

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

## 4. External-party treatment

SRS §1.4 lists School, Supplier and Walk-in Customer as outside parties that receive outputs; the §4.2 use-case table does not assign them authenticated application use cases. The diagram therefore draws dotted information-delivery lines to these parties, not solid actor-to-use-case associations. They have no login, account or BMS permission.

## 5. Diagram review checklist

- [x] UC-01 to UC-18 appear exactly once in the editable diagram source.
- [x] Every solid Admin/Staff association matches the actor column in SRS §4.2.
- [x] Add Product, Update Product and Delete Product connect only to Admin.
- [x] Staff has no association to Admin-only use cases.
- [x] External parties are outside the authentication boundary and are represented as output recipients.
- [ ] A second contributor independently verifies the actor assignments and approves the canonical SRS revision.
- [ ] Export the reviewed diagram and replace the old diagram on page 8 of the canonical SRS PDF.

## 6. Remaining formal-document action

The repository now contains an editable Mermaid source for the corrected diagram. The SRS PDF supplied by the instructor is a separate formal artifact; its page 8 still needs the diagram source rendered and inserted, then the PDF must be re-exported and reviewed. This Markdown file and diagram source do not claim that the PDF itself has already been replaced.
