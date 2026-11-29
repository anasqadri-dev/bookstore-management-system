# Software Quality Metrics Report

## 1. Purpose

This report presents the measured software quality results for the Bookstore Management System. It includes test pass rate, test coverage, response time and security checks.

## 2. Metric 1 - Test pass rate

**Formula:**

`Pass rate = (Passed tests / Executed tests) x 100`

### Local test execution - 29 November 2026

| Test group | Passed | Failed | Total |
|---|---:|---:|---:|
| Java backend tests (VS Code Test Explorer) | 239 | 0 | 239 |
| Frontend and Electron Node.js test scripts | 62 | 0 | 62 |
| **Total local tests** | **301** | **0** | **301** |

**Calculation:**

`(301 / 301) x 100 = 100%`

**Result: 100% of the local test executions passed.**

The 62 Node.js tests are made up of the following test files:

| Test file | Passed | Failed |
|---|---:|---:|
| runtime-core.test.cjs | 8 | 0 |
| accessibility-contract.test.mjs | 6 | 0 |
| api-contracts.test.mjs | 9 | 0 |
| api-core.test.mjs | 15 | 0 |
| backend-health.test.mjs | 4 | 0 |
| desktop-backup-contract.test.mjs | 5 | 0 |
| permissions-and-users.test.mjs | 4 | 0 |
| reports-model.test.mjs | 5 | 0 |
| sales-history-model.test.mjs | 4 | 0 |
| navigation-state.test.mjs | 2 | 0 |
| **Total** | **62** | **0** |

### GitHub Actions verification

The CI validation also recorded passing automated suites:

| Test group | Passed | Failed | Total |
|---|---:|---:|---:|
| Backend Maven tests | 244 | 0 | 244 |
| Frontend Node tests | 54 | 0 | 54 |
| Electron runtime tests | 8 | 0 | 8 |
| **Total CI tests** | **306** | **0** | **306** |

Evidence: [Backend CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832079), [Frontend CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169831982), and [Windows Desktop CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832116).

The frontend UI workflow also reported four UI test files passed.

## 3. Metric 2 - Code coverage

The VS Code Test Coverage view displayed the following overall BMS coverage:

<badge color="success">84.37% overall coverage</badge>

Coverage by area shown in the test coverage view:

| Area | Coverage |
|---|---:|
| Activity log | 76.39% |
| Backend bookstore | 28.57% |
| Backup | 79.03% |
| Common | 100.00% |
| Dashboard | 100.00% |
| Database | 84.73% |
| Health | 67.86% |
| Product | 83.71% |
| Purchase | 81.98% |
| Report | 100.00% |
| Sale | 79.21% |
| School | 82.14% |
| School order | 83.38% |
| Security | 91.87% |
| Supplier | 90.52% |
| User | 90.91% |

## 4. Metric 3 - Requirements coverage

The SRS contains 27 functional requirements and 14 non-functional requirements.

**Formula:**

`Requirements coverage = (Requirements linked to test cases / Total requirements) x 100`

| Requirement group | Total | Linked to test cases | Coverage |
|---|---:|---:|---:|
| Functional requirements | 27 | 27 | 100% |
| Non-functional requirements | 14 | 14 | 100% |
| **Total** | **41** | **41** | **100%** |

Every requirement is included in the Requirements Traceability Matrix.

## 5. Metric 4 - Backend API response time

The performance test used 20 samples for each of nine read APIs with a local test dataset on a GitHub-hosted Ubuntu runner. The table shows p95 response time.

| Backend API | p95 response time | Samples | SRS target |
|---|---:|---:|---:|
| Product list | 23 ms | 20 | ≤3,000 ms |
| Product search | 5 ms | 20 | ≤3,000 ms |
| Low-stock products | 3 ms | 20 | ≤3,000 ms |
| Dashboard | 5 ms | 20 | ≤3,000 ms |
| School list | 4 ms | 20 | ≤3,000 ms |
| Supplier list | 4 ms | 20 | ≤3,000 ms |
| Purchase-order list | 77 ms | 20 | ≤3,000 ms |
| Sales report | 7 ms | 20 | ≤3,000 ms |
| Inventory report | 11 ms | 20 | ≤3,000 ms |

**Result:** All nine measured backend API p95 values were below the 3-second SRS target.

Evidence: [Backend performance CI run](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030).

## 6. Metric 5 - Dependency security

| Security check | Result |
|---|---|
| Maven dependency scan | 86 packages checked; 0 vulnerabilities reported |
| npm high/critical audit | Passed |
| Controlled Log4Shell scanner test | Passed; the test scanner detected the deliberately vulnerable test dependency |

Evidence: [Backend CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030) and [Dependency Security Audit](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832043).

## 7. Overall quality result

The recorded local test execution achieved a 100% pass rate across 301 tests. GitHub Actions also recorded 306 passing automated tests. The code coverage view showed 84.37% overall BMS coverage, all 41 SRS requirements are linked to test cases, and all nine measured backend APIs were below the 3-second response target.

These results demonstrate the application's automated test quality, requirement coverage and backend performance.
