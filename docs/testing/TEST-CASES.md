# Test Case Catalogue

**Status - 29 November 2026:** This file contains 50 designed test cases. The "Actual result / evidence" column remains "Not run" where no individual execution record has been added. Automated backend, frontend and Electron CI results are reported separately in TEST-EXECUTION-AND-DEFECT-REPORT.md. They do not automatically change these manual test-case results.

When a case is run, replace "Not run" with the observed result, date, build/commit, tester and evidence link. Use Pass only when the expected result was observed and evidence was saved. Use Fail when the observed result differs, Blocked when a required setup is unavailable, and Not run when no attempt was made.


| Test ID | Requirement | Scenario / preconditions | Input / action | Expected result | Actual result / evidence |
|---|---|---|---|---|---|
| TC-01 | FR-01 | Active user exists | Login with valid username/password | Authenticated; permitted UI loads | Not run |
| TC-02 | FR-01, NFR-14 | Login screen open | Wrong password, blank username or blank password | Rejected; no protected access; clear message | Not run |
| TC-03 | FR-02, NFR-11 | Staff session active | Attempt Admin-only screen and API operation | UI/API deny access; no data or mutation | Not run |
| TC-04 | FR-02 | Admin session active | Open supported modules | Admin can access permitted modules | Not run |
| TC-05 | FR-03 | User authenticated | Logout, then request protected resource | Session invalidated; login required | Not run |
| TC-06 | FR-04 | Admin; unique SKU | Add complete valid product | Saved and visible with correct fields | Not run |
| TC-07 | FR-04, NFR-06 | Admin; inventory form open | Missing fields, duplicate SKU, invalid price/negative quantity | Rejected; invalid row not persisted | Not run |
| TC-08 | FR-05 | Existing product; Admin | Edit permitted details and save | Updates persist after refresh | Not run |
| TC-09 | FR-06, NFR-05 | Product exists; Admin | Confirm deletion | Confirmation precedes removal; references remain valid | Not run |
| TC-10 | FR-06, NFR-05 | Product exists; Admin | Cancel delete confirmation | Product remains unchanged | Not run |
| TC-11 | FR-07 | Product exists | Search exact SKU/title and partial term | Matching items shown accurately | Not run |
| TC-12 | FR-07 | Search available | Unknown term or malformed query | Empty result state; no unrelated item | Not run |
| TC-13 | FR-08 | Product quantity known | Open inventory and compare stock | Display equals persisted quantity | Not run |
| TC-14 | FR-09 | Stock equals minimum threshold | Open low-stock view | Product included according to threshold rule | Not run |
| TC-15 | FR-09 | Stock above minimum | Open low-stock view | Product not incorrectly included | Not run |
| TC-16 | FR-10 | Admin/Staff and available item | Complete single-item cash sale | Sale saved and receipt available | Not run |
| TC-17 | FR-10 | POS cart empty | Attempt checkout | Rejected; no sale or stock movement | Not run |
| TC-18 | FR-11 | Product available | Add one or more items | Correct item/quantity shown in cart | Not run |
| TC-19 | FR-11 | Stock less than requested quantity | Add/checkout above-stock quantity | Rejected; stock never negative | Not run |
| TC-20 | FR-12, NFR-04 | Known prices/quantities | Multi-item sale | Total equals hand calculation | Not run |
| TC-21 | FR-12 | Sale fixture | Test quantity 1 and maximum valid available quantity | Exact totals at numeric boundaries | Not run |
| TC-22 | FR-13 | Stock recorded before sale | Complete sale, reload inventory | Stock decreases by sold quantity once | Not run |
| TC-23 | FR-14 | Persisted sale exists | Retrieve receipt by sale ID | Saved items, quantities, price snapshots and total shown | Not run |
| TC-24 | FR-15 | Admin session | Register school with valid data | Persisted and selectable for order | Not run |
| TC-25 | FR-15, NFR-06 | Admin session | Submit school without required name | Validation error; no invalid row | Not run |
| TC-26 | FR-16 | Registered school and valid products | Create school order | Order/items persist with valid status | Not run |
| TC-27 | FR-16 | Registered school | Invalid/unavailable item or quantity | Rejected without partial invalid order | Not run |
| TC-28 | FR-17 | Saved school order | Generate quotation | Values match saved order data | Not run |
| TC-29 | FR-18 | School order in valid state | Apply permitted status transition | State persisted; illegal transition rejected | Not run |
| TC-30 | FR-19 | Admin session | Add supplier with valid details | Supplier persists and appears in list | Not run |
| TC-31 | FR-20 | Supplier/products exist; Admin | Create purchase order | PO/items persist with supported initial status | Not run |
| TC-32 | FR-21 | Eligible PO exists | Record goods received | Received amount recorded; stock increases exactly once | Not run |
| TC-33 | FR-22 | Sales over known dates | Generate sales report | Rows/totals match hand calculation | Not run |
| TC-34 | FR-23 | Product stock known | Generate inventory report | Values match persisted stock | Not run |
| TC-35 | FR-24 | Admin session | Create/update/deactivate Staff account as supported | User changes persist; access state correct | Not run |
| TC-36 | FR-25 | Database with known rows | Create backup | File created and SQLite integrity validated | Not run |
| TC-37 | FR-26 | Known-good backup and changed test DB | Restore and sign in again | Restored rows match backup; sessions invalidated | Not run |
| TC-38 | FR-27 | Saved receipt/report | Print and inspect preview/PDF | Content matches saved data; cancellation does not alter records | Not run; physical printer required |
| TC-39 | NFR-01 | Target PC, defined dataset | Time screen navigation, search, buttons | Every measured action ≤3 seconds; p50/p95 recorded | Not run; target PC |
| TC-40 | NFR-02 | Target PC, sale fixture | Time sale confirmation to persisted receipt | Completes ≤5 seconds | Not run; target PC |
| TC-41 | NFR-03 | Test DB and deterministic data | Execute 200 sales | 200 complete without errors or wrong totals/stock | Not run; attach run log |
| TC-42 | NFR-04 | Known fixture data | Compare reports/totals/stock to independent calculations | All compared values match | Not run |
| TC-43 | NFR-06 | Validation-enabled form/API | Submit malformed, missing, invalid and out-of-range values | Rejected; database unchanged | Not run |
| TC-44 | NFR-07 | Valid sale/order | Save, close/relaunch app, retrieve record | Confirmed saved record persists after restart | Not run |
| TC-45 | NFR-09 | Installed desktop app | Disable internet and perform core workflows | Core app works without internet | Not run; clean Windows needed |
| TC-46 | NFR-10 | Test database/user | Inspect credential storage and authenticate | Password hashed, not plaintext; login works | Not run; attach redacted evidence |
| TC-47 | NFR-11 | Staff account and Admin-only endpoints | Call Admin endpoints using Staff session | Backend denies access; no mutation | Not run |
| TC-48 | NFR-12 | Audit logging enabled | Perform login, sale, delete/admin action | Log includes action, actor and time without secrets | Not run |
| TC-49 | NFR-13 | Clean install and first-time Staff participant | Moderator-free task: login, find stock, sell item, review receipt, logout | Completes without developer help; time/errors/help requests recorded | Not run; participant needed |
| TC-50 | NFR-14 | Main screens and validation paths | Inspect labels; trigger success/error/confirmation | Clear labels and actionable messages | Not run |