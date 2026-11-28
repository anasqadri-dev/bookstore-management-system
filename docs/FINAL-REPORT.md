# Final Project Report — Bookstore Management System

**Course:** CS304 Software Quality Engineering, BS Software Engineering, Section A, Fall 2026  
**Institution:** Sukkur IBA University  
**Instructor:** Dr. Khursheed Ali  
**Team:** Muhammad Anas Qadri, Isra Memon, Muhammad Waleed  
**Project:** Bookstore Management System for Qadri Book Store, Shahi Bazaar, Rohri

**Status:** consolidation draft. Complete sections marked “to be completed” after final acceptance testing. No unperformed test or unsupported metric is claimed here.

## 1. Executive summary

The project is a local-first, single-store Bookstore Management System to reduce manual inventory, sales, school-order and supplier workflows. The approved proposal and SRS specify a Windows desktop application with Admin and Staff access, local SQLite data, cash POS, inventory, school bulk orders/quotations, supplier purchases, reports, backup/restore and receipt/report printing.

The repository contains a Spring Boot REST backend, Next.js/TypeScript frontend, Electron desktop runtime and Windows installer workflow. Backend, frontend and Electron test suites are present. Release status remains subject to manual target-machine acceptance described below.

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

| Module | Delivered behavior | Evidence / commit / screenshot |
|---|---|---|
| Authentication and roles | Admin/Staff sign-in, first Admin setup, session/logout | To be completed |
| Inventory | Product search, stock, low stock and product maintenance | To be completed |
| POS/receipts | Cash checkout, stock update, saved receipt | To be completed |
| School orders | School registration, orders, quotation/status | To be completed |
| Suppliers/purchasing | Supplier records, purchase orders, goods received | To be completed |
| Reports | Sales and inventory reports | To be completed |
| Administration | Staff account management and backup/restore | To be completed |
| Desktop | Electron process lifecycle, local services, packaging | To be completed |

## 6. Quality assurance

Reference the [SQA Plan](sqa/SOFTWARE-QUALITY-ASSURANCE-PLAN.md), [Code Review Checklist](sqa/CODE-REVIEW-CHECKLIST.md) and [GitHub Workflow](GITHUB-WORKFLOW.md). Record actual reviewer names, PR URLs, approvals, issues and checks. A merge alone does not prove peer review.

## 7. Testing

Reference [Test Plan](testing/TEST-PLAN.md), [Test Cases](testing/TEST-CASES.md) and [RTM](testing/REQUIREMENTS-TRACEABILITY-MATRIX.md).

| Test level | Evidence | Final result |
|---|---|---|
| Unit | JUnit/Mockito, Node and Electron helper suites | To be completed from final run |
| Integration | Spring/SQLite/API/session tests | To be completed from final run |
| System | Full Admin and Staff workflows | To be completed |
| UAT | First-time Staff task and user feedback | To be completed |
| Regression | Re-run impacted tests after fixes | To be completed |
| Release acceptance | Windows clean install, offline, backup/restore, printer, scaling, upgrade/uninstall | To be completed |

Attach CI URLs, terminal outputs, anonymized observation sheets and screenshots. Keep blocked/not-run items visible.

## 8. Defects and limitations

Use the [Execution and Defect Report](testing/TEST-EXECUTION-AND-DEFECT-REPORT.md) and [Triage Log](testing/DEFECT-TRIAGE-LOG.md). For each confirmed defect include reproduction, expected/actual behavior, severity, priority, fix PR/commit and retest case.

Open acceptance work at report preparation: offline clean-machine testing (#169), SDS alignment (#300), clerk usability (#297), performance (#296), SRS actor diagram correction (#293), printer testing (#291), responsive/scaling validation (#237), successful Maven vulnerability scan after NVD feed recovery (#302).

## 9. Quality metrics

Populate from [Quality Metrics Report](testing/QUALITY-METRICS-REPORT.md): pass rate, executed requirement coverage, retest effectiveness and optional defect density only if code size is measured consistently. Include formulas, denominators, sample sizes, release commit and raw evidence.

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
