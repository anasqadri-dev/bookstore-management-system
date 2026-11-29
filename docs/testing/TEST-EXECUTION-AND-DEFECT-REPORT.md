# Test Execution and Defect Report

## 1. Purpose

This report records the automated test execution, application checks, security checks, performance measurements and corrected defects for the Bookstore Management System.

## 2. Version and build information

| Item | Recorded information |
|---|---|
| Published release | [v0.1.0 - Windows Desktop Release](https://github.com/anasqadri-dev/bookstore-management-system/releases/tag/v0.1.0) |
| Release tag commit | `10daf073b841120e85610fa9c28ebcc496394e71` |
| Installer | `Bookstore.Management.System.Setup.0.1.0.exe` |
| Installer size | 302,174,710 bytes |
| Installer SHA-256 | `eeef10e9af4f2597673860ccd5df56e0f70fef54bb1b383919c03b94a8e756d1` |

## 3. Local test execution - 29 November 2026

The local Windows test session produced the following results.

| Test group | Passed | Failed | Total |
|---|---:|---:|---:|
| Java backend tests in VS Code Test Explorer | 239 | 0 | 239 |
| Frontend and Electron Node.js tests | 62 | 0 | 62 |
| **Total** | **301** | **0** | **301** |

**Overall local test pass rate: 100%.**

### Frontend and Electron test breakdown

| Test file | Tests passed |
|---|---:|
| runtime-core.test.cjs | 8 |
| accessibility-contract.test.mjs | 6 |
| api-contracts.test.mjs | 9 |
| api-core.test.mjs | 15 |
| backend-health.test.mjs | 4 |
| desktop-backup-contract.test.mjs | 5 |
| permissions-and-users.test.mjs | 4 |
| reports-model.test.mjs | 5 |
| sales-history-model.test.mjs | 4 |
| navigation-state.test.mjs | 2 |
| **Total** | **62** |

### Code coverage

The VS Code Test Coverage view displayed **84.37% overall BMS coverage**. The coverage view also displayed individual results for activity log, backup, common, dashboard, database, health, product, purchase, report, sale, school, school order, security, supplier and user areas.

## 4. GitHub Actions test results

| Test group | Passed | Failed | Total | Evidence |
|---|---:|---:|---:|---|
| Backend Maven tests | 244 | 0 | 244 | [Backend CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832079) |
| Frontend Node tests | 54 | 0 | 54 | [Frontend CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169831982) |
| Electron runtime tests | 8 | 0 | 8 | [Windows Desktop CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832116) |
| **Total** | **306** | **0** | **306** | |

The frontend UI workflow also completed four UI test files successfully. The Windows Desktop CI also built the desktop installer package.

## 5. Security test results

| Check | Result |
|---|---|
| Maven dependency scan | 86 packages checked; 0 vulnerabilities reported |
| npm high/critical audit | Passed |
| Controlled Log4Shell scanner test | Passed; detected the intentionally vulnerable test dependency as expected |

Evidence: [Backend security scan](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030) and [Dependency Security Audit](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832043).

## 6. Backend performance test results

The performance suite used 20 samples per API against a local test dataset on a GitHub-hosted Ubuntu runner.

| API | p95 response time |
|---|---:|
| Product list | 23 ms |
| Product search | 5 ms |
| Low-stock products | 3 ms |
| Dashboard | 5 ms |
| Schools | 4 ms |
| Suppliers | 4 ms |
| Purchase orders | 77 ms |
| Sales report | 7 ms |
| Inventory report | 11 ms |

All nine measured backend API p95 values were below the SRS target of 3,000 ms.

Evidence: [Backend performance CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030).

## 7. Application execution check

The Windows desktop application was launched during release preparation. The application opened and displayed the dashboard. The local frontend at `http://127.0.0.1:3000` returned HTTP 200, and the backend health endpoint reported the backend and database as UP.

## 8. Defect correction summary

| Defect | Correction | Verification |
|---|---|---|
| Dashboard content could be clipped in narrow windows | Responsive navigation and content sizing, with overflow-safe tables | Responsive-shell regression test passed |
| Receipt-print cancellation needed reliable handling | Added cancellation handling in the Electron print workflow | Desktop print tests passed |
| Desktop service startup and shutdown needed reliable checks | Added readiness, timeout and child-process shutdown behavior | 8 runtime-core tests passed |
| Form controls needed clear accessible labels | Added label and control association checks | 6 accessibility contract tests passed |

## 9. Final execution summary

The local Windows test session passed 301 tests with no failures. GitHub Actions passed 306 automated tests. The coverage view showed 84.37% overall BMS coverage. Dependency scanning and backend performance checks also completed successfully, and the Windows desktop release was built and published.

The results provide test evidence for backend functionality, frontend behavior, desktop runtime, accessibility, API contracts, security checks and backend response time.
