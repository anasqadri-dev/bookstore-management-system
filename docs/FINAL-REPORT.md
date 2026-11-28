# Final Project Report — Bookstore Management System

**Course:** CS304 Software Quality Engineering, BS Software Engineering, Section A, Fall 2026  
**Institution:** Sukkur IBA University  
**Instructor:** Dr. Khursheed Ali  
**Team:** Muhammad Anas Qadri, Isra Memon, Muhammad Waleed  
**Project:** Bookstore Management System for Qadri Book Store, Shahi Bazaar, Rohri

**Status:** implementation and CI evidence consolidated on the release-candidate branch. Manual shop-PC acceptance, canonical SRS/SDS PDF revisions and independent team sign-off remain outstanding. No unperformed test or unsupported metric is claimed here.

## 1. Executive summary

The project is a local-first, single-store Bookstore Management System to reduce manual inventory, sales, school-order and supplier workflows. The approved proposal and SRS specify a Windows desktop application with Admin and Staff access, local SQLite data, cash POS, inventory, school bulk orders/quotations, supplier purchases, reports, backup/restore and receipt/report printing.

The repository contains a Spring Boot REST backend, Next.js/TypeScript frontend, Electron desktop runtime and Windows installer workflow. On PR #385 commit `09a52e83447ff81d9ecb8c7457b59d92ff86da9e`, Backend CI, Frontend CI, Dependency Security Audit and Windows Desktop CI all passed. The backend scan analyzed 86 Maven packages and reported 0 vulnerabilities; the controlled Log4Shell fixture test correctly detected CVE-2021-44228 and returned non-zero. The Windows run created and uploaded the NSIS installer (artifact SHA-256 `657fbe94ecfbea5ead9159ff006448bb22a38acf295c2d6a42c2041b82023ef9`). Release status remains subject to manual target-machine acceptance described below.

## 2. Problem and objectives

The proposal describes manual stock tracking, possible stock shortages, delayed school bulk orders, billing difficulties and loosely tracked purchases/sales.

Objectives:
- Reduce manual work and errors.
- Improve stock and low-stock visibility.
- Process cash sales, update stock and create receipts.
- Track school orders and quotations.
- Track suppliers, purchase orders and goods received.
- Produce sales/inventory reports and support accounts and database backup/restore.

SQE objectives:
- Define testable FRs/NFRs and acceptance criteria.
- Review requirements/design/code.
- Perform unit, integration, system and UAT.
- Classify, fix and retest defects.
- Measure quality from real evidence.
- Use GitHub issues, PRs and version control.

## 3. Scope

**In scope:** inventory; cash POS/receipts; school registration/orders/quotations/status; suppliers/purchase orders/goods received; reports; Admin/Staff authentication; user management; backup/restore; printing.

**Out of scope:** e-commerce, external payment gateways, multi-branch/franchise, AI forecasting and mobile app.

**Alignment note:** delivered UI includes Sales History and a separate Purchase Orders navigation item. Their formal scope/SDS alignment is tracked in issue #300. Do not silently treat them as original SRS requirements.

## 4. Architecture and design

The submitted SDS describes an Electron shell, frontend UI, Spring Boot API and local SQLite database. Backend design remains Controller → Service → Repository → Entity/data model.

Repository folders: backend-bookstore-management-system/, frontend/, desktop/, docs/ and .github/.

Insert reviewed architecture diagram, ER diagram, screen list and UI prototype screenshots after canonical SDS update and review.

## 5. Implementation summary

| Module | Delivered behavior | Evidence / source |
|---|---|---|
| Authentication and roles | Admin/Staff sign-in, first Admin setup, backend session/logout and server-side role authorization | `frontend/src/components/Login.tsx`, `AdminSetup.tsx`, `frontend/src/lib/permissions.mjs`, backend `user/` and security packages |
| Inventory | Product search, stock, low stock and Admin product maintenance | `frontend/src/components/BooksInventory.tsx`, backend `product/controller`, `product/service`, `product/repository` |
| POS/receipts | Cash checkout, stock update, persisted receipt retrieval, print and reprint workflow | `frontend/src/components/SalesPOS.tsx`, `SalesHistory.tsx`, backend `sale/`, desktop print IPC |
| School orders | School registration, order creation and quotation/status workflow | `frontend/src/components/SchoolOrders.tsx`, backend `school/` and `schoolorder/` |
| Suppliers/purchasing | Supplier records, purchase orders and goods-received workflow | `frontend/src/components/Suppliers.tsx`, `PurchaseOrders.tsx`, backend `supplier/` and `purchase/` |
| Reports | Sales and inventory reports | `frontend/src/components/Reports.tsx`, backend `report/` |
| Administration | Staff account management and database backup/restore | `frontend/src/components/Settings.tsx`, backend `user/` and `backup/`, desktop backup IPC |
| Desktop | Electron process lifecycle, local services, bundled Java runtime and NSIS packaging | `desktop/main.cjs`, `preload.cjs`, `.github/workflows/desktop-windows.yml`; Windows Desktop CI #46170831992 |

## 6. Quality assurance

Reference the [SQA Plan](sqa/SOFTWARE-QUALITY-ASSURANCE-PLAN.md), [Code Review Checklist](sqa/CODE-REVIEW-CHECKLIST.md) and [GitHub Workflow](GITHUB-WORKFLOW.md). Record actual reviewer names, PR URLs, approvals, issues and checks. A merge alone does not prove peer review.

## 7. Testing

Reference [Test Plan](testing/TEST-PLAN.md), [Test Cases](testing/TEST-CASES.md) and [RTM](testing/REQUIREMENTS-TRACEABILITY-MATRIX.md).

| Test level | Evidence | Final result |
|---|---|---|
| Unit | JUnit/Mockito, Node and Electron helper suites | Backend CI and Frontend CI passed on PR #385 code revision |
| Integration | Spring/SQLite/API/session tests and receipt-flow component integration | Backend CI and Frontend CI passed; CI does not prove a shop-PC workflow |
| System | Full Admin and Staff workflows | Not yet executed end-to-end on the target Windows installation |
| UAT | First-time Staff task and user feedback | Not run; representative first-time participant needed |
| Regression | Receipt persistence/printing/cancellation, responsive shell and backend API performance tests | Automated suites passed on PR #385 code revision |
| Release acceptance | Windows clean install, offline, backup/restore, printer, scaling, upgrade/uninstall | Not run on a clean shop PC; remains open |

Attach CI URLs, terminal outputs, anonymized observation sheets and screenshots. Keep blocked/not-run items visible.

## 8. Defects and limitations

Use the [Execution and Defect Report](testing/TEST-EXECUTION-AND-DEFECT-REPORT.md) and [Triage Log](testing/DEFECT-TRIAGE-LOG.md). For each confirmed defect include reproduction, expected/actual behavior, severity, priority, fix PR/commit and retest case.

Open acceptance work after this code/documentation pass: offline clean-machine testing (#169), canonical SDS PDF update and second-member review (#300), first-time-clerk usability (#297), target-PC/frontend performance (#296), canonical SRS PDF update and second-member review (#293), physical thermal-printer acceptance (#291), actual Windows scaling/narrow-window validation (#237), and peer sign-off of the SQA/PR review requirement. Dependency scanning is implemented and passed the latest report checks (86 packages, 0 findings); issue #302 can be closed after PR #385 merges.

## 9. Quality metrics

The latest backend CI performance run [#46170832030](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030) recorded 20 samples per read endpoint against a deterministic 200-record local fixture. Observed backend API p95 values: product list 23 ms, product search 5 ms, low-stock 3 ms, dashboard 5 ms, schools 4 ms, suppliers 4 ms, purchase orders 77 ms, sales report 7 ms, inventory report 11 ms. These were measured on a GitHub-hosted runner and are not target-PC or frontend navigation measurements. Test pass rate and executed requirements coverage are not calculated because all 50 designed test cases have not yet been individually executed. See [Quality Metrics Report](testing/QUALITY-METRICS-REPORT.md) for denominators and evidence.

## 10. Final release acceptance

Complete the [Windows Acceptance Checklist](../desktop/WINDOWS-ACCEPTANCE-CHECKLIST.md):
- Clean Windows 10/11 install without developer runtimes.
- Offline startup and core workflows.
- SQLite persistence after restart.
- Verified backup/restore and session invalidation.
- Physical printer output at target paper width.
- 100%, 125%, 150% scaling, narrow-window and keyboard checks.
- Shutdown, upgrade and uninstall with user data preserved.

## 11. Team contributions

The proposal assigns:
- **Muhammad Anas Qadri:** project coordination, architecture and integration.
- **Isra Memon:** UI/UX and feature development.
- **Muhammad Waleed:** QA and testing.

Update with actual commits, issues, PRs, reviews, tests and documents from each member. Do not infer actual contributions solely from planned roles.

## 12. Future improvements

Recommendations must follow observed defects and test evidence. Possible in-scope improvements include broader UI regression, accessibility checks, measured performance optimization and improved recovery guidance. Do not add online payment, e-commerce, mobile or AI features without explicit scope approval.

## 13. Appendices

A. Approved proposal, SRS, SDS and submitted SQA Plan.  
B. Reviewed architecture/database diagrams.  
C. Test records and RTM.  
D. Defect issue list and retest evidence.  
E. Raw metric measurements and calculations.  
F. Installer information and SHA-256.  
G. Screenshots and individual contribution evidence.
