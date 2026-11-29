# Software Quality Metrics Report

**Project:** Bookstore Management System (BMS)  
**Course:** CS304 - Software Quality Engineering  
**Updated:** 29 November 2026

## 1. Purpose

This report shows simple measurements collected from the project's automated tests and performance checks. Each result includes its source so it can be checked.

The project SQA Plan sets these main targets:

- At least 90% of executed test cases should pass.
- Every functional and non-functional requirement should have a test case.
- Search and buttons should respond within 3 seconds.
- A sale should finish within 5 seconds.
- The system should handle 200 sales per day without errors.

A planned test is not counted as a passed test. A result is included only when there is evidence for it.

## 2. Metric 1 - Automated test pass rate

**What it means:** The percentage of automated tests that passed.

**Formula:**

`Pass rate = (Passed tests / Executed tests) x 100`

| Automated test group | Passed | Failed | Total |
|---|---:|---:|---:|
| Backend Maven tests | 244 | 0 | 244 |
| Frontend Node tests | 54 | 0 | 54 |
| Electron runtime tests | 8 | 0 | 8 |
| **Total** | **306** | **0** | **306** |

**Calculation:**

`(306 / 306) x 100 = 100%`

<badge color="success">100% of the recorded automated tests passed</badge>

**Evidence:**
- [Backend CI run #46169832079](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832079)
- [Frontend CI run #46169831982](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169831982)
- [Windows Desktop CI run #46169832116](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832116)

The frontend UI workflow also reported four test files passed. That is recorded separately because the log does not provide a confirmed combined test count for those files.

**Meaning:** The automated tests listed above passed. This does not mean all 50 manually designed test cases passed. The manual test case catalogue still has no individual execution results.

## 3. Metric 2 - Requirements test design coverage

**What it means:** This checks whether every SRS requirement has at least one planned test case.

The SRS contains:
- 27 functional requirements (FR-01 to FR-27).
- 14 non-functional requirements (NFR-01 to NFR-14).

**Formula:**

`Design coverage = (Requirements with a mapped test / Total requirements) x 100`

| Requirement group | Requirements | Requirements with a mapped test | Design coverage |
|---|---:|---:|---:|
| Functional requirements | 27 | 27 | 100% |
| Non-functional requirements | 14 | 14 | 100% |
| **Total** | **41** | **41** | **100%** |

**Calculation:**

`(41 / 41) x 100 = 100%`

**Meaning:** Every requirement is linked to at least one planned test in the RTM. This is design coverage only. It does not prove that every requirement was tested in the running application.

### Actual execution of the 50 designed test cases

The test case catalogue contains TC-01 to TC-50. No individual Pass/Fail result has been recorded for those 50 cases in the catalogue.

`Recorded individual test execution = 0 / 50`

This is not the same as the 306 automated test results above. The automated tests and the 50 manually designed test cases are recorded separately.

## 4. Metric 3 - Backend API response time

**What it means:** This checks how long the backend took to answer common read requests. The report uses the p95 result, which means 95% of the recorded responses were at or below that time.

The SRS target for interactive actions is 3,000 milliseconds (3 seconds). The table below compares backend API measurements with that number. These measurements were taken on a GitHub-hosted Ubuntu runner, not on the bookstore's Windows PC.

| Backend API | p95 response time | Samples | 3,000 ms comparison |
|---|---:|---:|---|
| Product list | 23 ms | 20 | Below target |
| Product search | 5 ms | 20 | Below target |
| Low-stock products | 3 ms | 20 | Below target |
| Dashboard | 5 ms | 20 | Below target |
| School list | 4 ms | 20 | Below target |
| Supplier list | 4 ms | 20 | Below target |
| Purchase-order list | 77 ms | 20 | Below target |
| Sales report | 7 ms | 20 | Below target |
| Inventory report | 11 ms | 20 | Below target |

**Result:** 9 of 9 measured backend API p95 values were below 3,000 ms.

**Evidence:** [Backend performance CI run #46170832030](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030).

**Meaning:** The measured backend requests were fast on the CI runner. This result does not prove that every screen, button or sale meets the SRS target on the low-spec Windows shop computer. Frontend navigation and sale-to-receipt time still need target-computer measurements.

## 5. Additional security check

The automated Maven dependency scan checked **86 packages** and reported **0 vulnerabilities** in the recorded scan. The npm high/critical audit passed. The controlled Log4Shell test also worked as expected: it detected the deliberately vulnerable test item and returned a failure result.

Evidence:
- [Backend CI and dependency report #46170832030](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030)
- [Dependency Security Audit #46170832002](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832002)

This result applies to the dependencies and vulnerability information available during that scan. It is not a promise that future versions or future vulnerabilities will not exist.

## 6. Metrics that cannot be calculated yet

| Metric | Current result | Why it is not calculated |
|---|---|---|
| Manual test pass rate for TC-01 to TC-50 | Not available | Individual test results are not recorded in the test case catalogue. |
| Executed requirements coverage | Not available | There is no complete list showing which SRS requirements have an individually executed test and evidence. |
| Retest effectiveness | Not available | A complete list of fixed defects with successful retest results is not available. |
| Defect density | Not calculated | The project does not have a recorded source-code size in thousands of lines (KLOC) and a matching confirmed defect count. |
| 200 sales per day | Not measured | A recorded 200-sale run with its results is not available. |
| Frontend response time and sale-to-receipt time | Not measured on target PC | The required low-spec Windows shop computer measurement is not recorded. |

A blank or unavailable value is not treated as zero and is not guessed.

## 7. Overall result

The available evidence shows that the recorded automated backend, frontend and Electron tests passed, all 41 SRS requirements have a planned test mapping, and nine backend read APIs had p95 values below 3,000 ms on a GitHub-hosted runner.

The project still does not have individual results for the 50 designed test cases or full manual acceptance evidence for the shop computer, physical printer, first-time Staff user and 200-sales/day target.

## 8. Recommendations

1. Run the 50 designed test cases and record the actual result, date and evidence for each one.
2. Test the installed application on the supported Windows computer without internet.
3. Measure the main screens and sale-to-receipt time on that computer.
4. Test receipt printing with the actual shop printer.
5. Ask a first-time Staff user to complete the normal work and record the result.
6. Update this report only when the new evidence is available.

**Conclusion:** The automated test pass rate is 100% for the recorded automated suites. The remaining manual results must still be collected before claiming that all quality targets have passed.
