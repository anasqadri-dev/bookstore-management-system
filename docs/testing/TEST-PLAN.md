# Test Plan - Bookstore Management System

**Status - 29 November 2026:** The test plan and 50 test cases have been prepared. Automated CI suites have recorded passing results, but the 50 catalogue cases have not been individually marked with actual execution evidence. Full system testing, first-time user acceptance, target Windows performance, physical printer and clean-machine offline acceptance are not recorded as completed.


## 1. Purpose and objectives

Verify FR-01–FR-27 and NFR-01–NFR-14 for the single-store, offline-first Windows application. Validate authentication, roles, inventory, cash sales, school orders, suppliers/purchasing, reports, users, backup/restore and printing; verify data correctness, persistence, validation, authorization, audit and offline behavior; execute unit/integration/system/UAT/regression; classify and retest defects; calculate metrics only from evidence.

## 2. Scope

**In scope:** SRS functional and non-functional requirements; local database persistence; REST API; frontend workflows; Electron lifecycle; Windows packaging; receipt/report printing.

**Out of scope:** online shopping/e-commerce, online payments, multi-branch/franchise, AI forecasting and mobile apps. School, Supplier and Walk-in Customer are external actors, not login users.

## 3. Test levels and ownership

| Level | Coverage | Responsibility |
|---|---|---|
| Unit | Services, calculators, validators, permissions and helpers | Feature developer; Waleed coordinates QA |
| Integration | Controllers/services/repositories, SQLite, transactions, session and API contracts | Waleed with Anas and Isra |
| System | End-to-end Admin and Staff workflows | Muhammad Waleed |
| UAT | Representative shop-clerk tasks and business acceptance | Whole team; shop representative if available |
| Regression | Re-run impacted tests after defect fixes | Waleed |
| Release acceptance | Installer, offline use, persistence, Windows scaling, printer, upgrade/uninstall | Whole team on target Windows PC |

## 4. Environment

**Automated:** JDK 25 and Maven Wrapper for backend; Node.js 22/npm for frontend; pinned Electron/electron-builder; isolated test SQLite databases; Node test runner, Vitest/RTL; GitHub Actions. Tests must not touch the live bookstore database.

**Manual acceptance:** Windows 10/11 counter PC, clean non-production database, test Admin/Staff users, internet disabled for offline check, actual printer. Record OS build, CPU/RAM/storage, scaling, app commit, dataset and test date.

## 5. Test data

Use synthetic data only: unique valid products, a low-stock product, zero-stock product, duplicate SKU, invalid price/quantity, one test school, one supplier, Admin and Staff accounts, single/multi-item sales, insufficient-stock sale, date-bounded report fixtures, known-good backup and deliberately invalid backup file.

Do not use real customer personal data or production credentials.

## 6. Design techniques

- Equivalence Partitioning (EP): valid and invalid classes for credentials, SKU, price, stock, quantities, actors, dates, files and roles.
- Boundary Value Analysis (BVA): immediately below/at/above numeric and string limits.
- Positive testing: valid workflows.
- Negative testing: invalid, duplicate, unavailable, unauthorized and failure cases.
- State transition: order lifecycle, sessions and backup/restore lifecycle.

Detailed cases are in TEST-CASES.md; partitions and boundaries are in BVA-EP-ANALYSIS.md.

## 7. Entry criteria

Requirement and acceptance condition identified; build/commit and environment recorded; isolated test data prepared; services available; preconditions and expected result documented.

## 8. Execution procedure

1. Check out and record exact commit/build.
2. Use a clean isolated test database, never the real store database.
3. Run relevant automated test suite and save CI/terminal link.
4. Run manual test with documented case ID and data.
5. Record actual result, outcome and evidence path/URL.
6. For each failure, create/update GitHub issue with reproduction steps, expected/actual, severity and priority.
7. Fix in focused branch/PR with regression coverage.
8. Retest original case and adjacent regression cases; record commit and outcome.
9. Update RTM, defect log and metrics.

Outcome definitions: Pass = expected result observed with evidence; Fail = result differs; Blocked = prerequisite/environment unavailable; Not run = no attempt. A case with no actual-result evidence is not a pass.

## 9. Commands (Windows PowerShell)

Backend, from backend-bookstore-management-system:

    .\mvnw.cmd clean test

Frontend, from frontend:

    npm ci
    npm test
    npm run test:ui
    npm run lint
    npm run build

Electron runtime, from desktop:

    npm install
    npm test

CI evidence proves only the configured steps that actually ran, not physical acceptance.

## 10. Exit criteria

All planned cases have an outcome/evidence or explicit blocked/not-run status; all High cases pass; ≥90% overall pass rate among executed cases; all SRS requirements mapped and executed coverage reported separately; no Critical/High unresolved defect remains for final demo; backup/restore fidelity verified; offline, Windows installer, printer, target-PC performance and first-time-clerk acceptance recorded; limitations listed.

## 11. Related records

- [Test Cases](TEST-CASES.md)
- [Requirements Traceability Matrix](REQUIREMENTS-TRACEABILITY-MATRIX.md)
- [Test Execution and Defect Report](TEST-EXECUTION-AND-DEFECT-REPORT.md)
- [Defect Triage Log](DEFECT-TRIAGE-LOG.md)
- [Quality Metrics Report](QUALITY-METRICS-REPORT.md)
- [Windows Acceptance Checklist](../../desktop/WINDOWS-ACCEPTANCE-CHECKLIST.md)
