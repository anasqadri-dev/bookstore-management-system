# Software Quality Metrics Report

**Baseline:** SQA Plan QO-1–QO-6 and SRS NFR-01–NFR-14.  
**Status:** Definitions and evidence tables prepared. Blank values are not results and must be populated only from actual test records.

## 1. Metric: Test pass rate

Formula: Passed test cases ÷ Executed test cases × 100.

Executed = Passed + Failed. Exclude Blocked and Not run. Report high-priority case pass count separately.

Target: overall pass rate at least 90%; all High-priority cases pass.

| Run / build | Passed | Failed | Executed | Pass rate | High-priority passed / executed | Evidence |
|---|---:|---:|---:|---:|---|---|
| Final regression | | | | | | |

## 2. Metric: Requirements test coverage

Formula: Requirements with at least one executed test ÷ Total requirements × 100.

The SRS contains 27 FRs and 14 NFRs (41 combined). A mapped but unexecuted case does not count. A failed but executed case counts as tested coverage, not as a passed requirement.

| Requirement group | Total | With mapped test | Design coverage | With ≥1 executed test | Executed coverage |
|---|---:|---:|---:|---:|---:|
| Functional | 27 | 27 | 100% mapping | | |
| Non-functional | 14 | 14 | 100% mapping | | |
| Combined | 41 | 41 | 100% mapping | | |

The 100% values above describe the current authored RTM design mapping only, not executed test coverage.

## 3. Metric: Retest effectiveness

Formula: Fixed defects with successful retest ÷ Defects retested × 100.

| Reporting period | Defects fixed | Defects retested | Successful retests | Retest effectiveness | Critical/High open | Evidence |
|---|---:|---:|---:|---:|---:|---|
| Final regression | | | | | | |

A code merge without a successful retest is not a successful retest.

## 4. Optional metric: Defect density

Only report if a consistent source-size measure is collected from the same revision.

Formula: Confirmed defects ÷ KLOC.

| Source commit | Source KLOC | Confirmed defects | Defects/KLOC | Counting tool and exclusions |
|---|---:|---:|---:|---|
| | | | | |

Do not divide open GitHub issue count by repository size or guessed LOC.

## 5. Performance evidence

| Metric | SRS target | Actual result | Hardware/dataset | Evidence |
|---|---|---|---|---|
| Backend API p95 — product list | ≤3,000 ms | 25 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46167250074 |
| Backend API p95 — product search | ≤3,000 ms | 9 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46167250074 |
| Backend API p95 — low-stock products | ≤3,000 ms | 5 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46167250074 |
| Backend API p95 — dashboard | ≤3,000 ms | 7 ms | GitHub-hosted Ubuntu runner; local 200-record fixture; 20 samples | Backend CI #46167250074 |
| Backend API p95 — schools | ≤3,000 ms | 6 ms | GitHub-hosted Ubuntu runner; 200 seeded schools; 20 samples | Backend CI #46167250074 |
| Backend API p95 — suppliers | ≤3,000 ms | 5 ms | GitHub-hosted Ubuntu runner; 200 seeded suppliers; 20 samples | Backend CI #46167250074 |
| Backend API p95 — purchase orders | ≤3,000 ms | 99 ms | GitHub-hosted Ubuntu runner; 200 seeded purchase orders; 20 samples | Backend CI #46167250074 |
| Backend API p95 — sales report | ≤3,000 ms | 17 ms | GitHub-hosted Ubuntu runner; 200 seeded sales; 20 samples | Backend CI #46167250074 |
| Backend API p95 — inventory report | ≤3,000 ms | 9 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46167250074 |
| Frontend navigation/action p95 | ≤3,000 ms | Not measured | Target Windows PC needed | See PERFORMANCE-AND-USABILITY-ACCEPTANCE.md |
| Sale-to-receipt | ≤5,000 ms | Not measured here | Target Windows PC needed | TC-40 |
| 200 sales/day | 200 transactions without errors | Not measured here | Defined fixture/local DB | TC-41 |

Record p50, p95, maximum, sample count, warm/cold state, dataset size and full hardware configuration. Do not report one best timing.

## 6. Evidence limitations

- RTM mapping demonstrates planned design coverage, not executed coverage.
- CI proves only the suites/configured steps that ran; it does not prove physical printer, offline clean-machine, target hardware performance or first-time clerk acceptance.
- The Dependency-Check run that failed because NVD returned HTTP 524 is an incomplete scan; do not count it as a successful security scan.
- Populate final metric values only after test records and raw evidence are committed.
