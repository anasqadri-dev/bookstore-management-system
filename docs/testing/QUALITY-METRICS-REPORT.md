# Software Quality Metrics Report

## 1. Metric: Test pass rate

Formula: Passed test cases ÷ Executed test cases × 100.

Executed = Passed + Failed. Exclude Blocked and Not run. Report high-priority case pass count separately.

Target: overall pass rate at least 90%; all High-priority cases pass.

## 2. Metric: Requirements test coverage

Formula: Requirements with at least one executed test ÷ Total requirements × 100.

The SRS contains 27 FRs and 14 NFRs (41 combined). A mapped but unexecuted case does not count. A failed but executed case counts as tested coverage, not as a passed requirement.

| Requirement group | Total | With mapped test | Design coverage |
|---|---:|---:|---:|
| Functional | 27 | 27 | 100% mapping |
| Non-functional | 14 | 14 | 100% mapping |
| Combined | 41 | 41 | 100% mapping |

## 3. Metric: Retest effectiveness

Formula: Fixed defects with successful retest ÷ Defects retested × 100.

A code merge without a successful retest is not a successful retest.

## 4. Optional metric: Defect density

Only report if a consistent source-size measure is collected from the same revision.

Formula: Confirmed defects ÷ KLOC.

## 5. Performance evidence

| Metric | SRS target | Actual result | Hardware/dataset | Evidence |
|---|---|---|---|---|
| Backend API — product list | ≤3,000 ms | 23 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46170832030 |
| Backend API — product search | ≤3,000 ms | 5 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46170832030 |
| Backend API — low-stock products | ≤3,000 ms | 3 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46170832030 |
| Backend API — dashboard | ≤3,000 ms | 5 ms | GitHub-hosted Ubuntu runner; local 200-record fixture; 20 samples | Backend CI #46170832030 |
| Backend API — schools | ≤3,000 ms | 4 ms | GitHub-hosted Ubuntu runner; 200 seeded schools; 20 samples | Backend CI #46170832030 |
| Backend API — suppliers | ≤3,000 ms | 4 ms | GitHub-hosted Ubuntu runner; 200 seeded suppliers; 20 samples | Backend CI #46170832030 |
| Backend API — purchase orders | ≤3,000 ms | 77 ms | GitHub-hosted Ubuntu runner; 200 seeded purchase orders; 20 samples | Backend CI #46170832030 |
| Backend API — sales report | ≤3,000 ms | 7 ms | GitHub-hosted Ubuntu runner; 200 seeded sales; 20 samples | Backend CI #46170832030 |
| Backend API — inventory report | ≤3,000 ms | 11 ms | GitHub-hosted Ubuntu runner; 200 seeded products; 20 samples | Backend CI #46170832030 |
| Frontend navigation/action | ≤3,000 ms | Not measured | Target Windows PC needed | See PERFORMANCE-AND-USABILITY-ACCEPTANCE.md |
| Sale-to-receipt | ≤5,000 ms | Not measured here | Target Windows PC needed | TC-40 |
| 200 sales/day | 200 transactions without errors | Not measured here | Defined fixture/local DB | TC-41 |

## 6. Evidence limitations

- RTM mapping demonstrates planned design coverage, not executed coverage.
- CI proves only the suites/configured steps that ran; it does not prove physical printer, offline clean-machine, target hardware performance or first-time clerk acceptance.
- The Dependency-Check run that failed because NVD returned HTTP 524 is an incomplete scan; do not count it as a successful security scan.
- Populate final metric values only after test records and raw evidence are committed.
