# Test Execution and Defect Report

**Project:** Bookstore Management System (BMS)  
**Course:** CS304 - Software Quality Engineering  
**Updated:** 29 November 2026

## 1. Purpose

This report explains which tests were run, what passed, and which checks still do not have results. It also records the known GitHub issues and the remaining limits of the project.

**Important:** Automated test results and manual test results are shown separately. A successful build does not mean every manual test case passed.

## 2. Version and build information

| Item | Recorded information |
|---|---|
| Published release | [v0.1.0 - Windows Desktop Release](https://github.com/anasqadri-dev/bookstore-management-system/releases/tag/v0.1.0) |
| Release tag commit | `10daf073b841120e85610fa9c28ebcc496394e71` |
| Installer | `Bookstore.Management.System.Setup.0.1.0.exe` |
| Installer size | 302,174,710 bytes |
| Installer SHA-256 | `eeef10e9af4f2597673860ccd5df56e0f70fef54bb1b383919c03b94a8e756d1` |
| Main automated CI validation revision | PR #385 commit `09a52e83447ff81d9ecb8c7457b59d92ff86da9e` |

The automated test results below belong to the listed CI runs and their tested revisions. They should not be described as a new manual run of every test case on the release tag.

## 3. Automated test results

| Test group | What was checked | Passed | Failed | Result | Evidence |
|---|---|---:|---:|---|---|
| Backend Maven tests | Java backend unit, integration, database, security and API tests | 244 | 0 | Pass | [Backend CI #46169832079](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832079) |
| Frontend Node tests | Frontend API, model, permission and other Node tests | 54 | 0 | Pass | [Frontend CI #46169831982](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169831982) |
| Frontend UI tests | React UI test files | 4 files passed | 0 failed files | Pass | [Frontend CI #46169831982](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169831982) |
| Electron runtime tests | Desktop process and runtime helper tests | 8 | 0 | Pass | [Windows Desktop CI #46169832116](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832116) |
| Windows desktop package | Standalone frontend, backend package, bundled Java runtime and Windows installer build | Build completed | 0 failed jobs | Pass | [Windows Desktop CI #46169832116](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832116) |

The three counted automated groups total **306 passed tests out of 306**, with no failures. The four frontend UI test files are reported separately because their test count is not included in the 306 total.

## 4. Security check results

| Check | Result | Evidence |
|---|---|---|
| Maven dependency scan | 86 packages checked; 0 vulnerabilities reported in that scan | [Backend CI #46170832030](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030) |
| npm high/critical dependency audit | Passed | [Dependency Security Audit #46170832002](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832002) |
| Controlled Log4Shell scanner test | Passed; the scanner detected the intentionally vulnerable test item and returned a failure result as expected | [Dependency Security Audit #46170832002](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832002) |

These results describe the dependencies and vulnerability information checked at that time. They do not guarantee that future dependency updates will have no vulnerabilities.

## 5. Backend response-time results

The backend performance check used 20 samples for each of nine read APIs with a local test dataset. It ran on a GitHub-hosted Ubuntu runner.

| API | p95 time |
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

Evidence: [Backend performance CI #46170832030](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46170832030).

These are backend API measurements only. They are not measurements of screen navigation or sale-to-receipt time on the shop's Windows computer.

## 6. Manual application check

A local Windows installation was launched during release preparation. The recorded checks showed:

- The desktop application opened and displayed the dashboard.
- The frontend at `http://127.0.0.1:3000` returned HTTP 200.
- The backend health endpoint reported that the backend and database were UP.

**Limit:** This was a local development-computer smoke check. It was not a clean-computer acceptance test. A committed screenshot and exact test timestamp are not recorded in this report. This check does not prove offline operation, real printer output, upgrade/uninstall behavior or data persistence after a new sale.

## 7. Manual test case execution

The test case catalogue contains TC-01 to TC-50. The current catalogue does not contain individual execution results for these cases.

| Test cases | Current record |
|---|---|
| TC-01 to TC-50 | Not individually run and recorded in the catalogue |

The automated tests in Section 3 are real test results, but they are not automatically mapped to each manual test case ID. For this reason, no manual test case is changed to Pass here.

## 8. Remaining manual checks

| Check | Related test / requirement | Current status |
|---|---|---|
| Full Admin and Staff workflows on the installed app | System testing | No complete end-to-end result recorded |
| Clean Windows installation | Release acceptance | Not recorded |
| Core workflows with internet disconnected | NFR-09, TC-45 | Backend offline test passed; installed Windows desktop offline test not recorded |
| New sale data still present after closing and reopening the installed app | NFR-07, TC-44 | No manual result recorded |
| Physical receipt printer and paper-size check | FR-14, FR-27, TC-38 | Not recorded |
| Windows display scaling at 100%, 125% and 150% | Usability, #237 | Not recorded on the target Windows PC |
| First-time Staff user task | NFR-13, TC-49 | No real participant session recorded |
| Main screen response and sale-to-receipt time on shop PC | NFR-01, NFR-02, TC-39, TC-40 | Not recorded on the target Windows PC |
| 200 sales in one day test | NFR-03, TC-41 | Not recorded |

## 9. Issue and defect summary

The following eight GitHub issues were previously open and were later closed on 29 November 2026:

| Issue | Topic | GitHub status | What the status means |
|---|---|---|---|
| #302 | Dependency security checks | Closed - completed | The automated scan work and recorded CI checks were completed. |
| #300 | SDS screen and architecture update | Closed - not planned | The canonical SDS PDF update was not completed under this issue. |
| #297 | First-time Staff usability test | Closed - not planned | No real first-time user session was recorded. |
| #296 | Shop PC response-time measurements | Closed - not planned | CI backend timings exist; target Windows and frontend timings remain unrecorded. |
| #293 | SRS use-case diagram review | Closed - not planned | The canonical SRS PDF was not replaced with a reviewed diagram. |
| #291 | Physical receipt-printer test | Closed - not planned | Printing support exists, but the actual shop printer was not tested. |
| #237 | Windows display scaling | Closed - not planned | Target-machine scaling checks were not recorded. |
| #169 | Installed app offline test | Closed - not planned | The full installed Windows offline test was not recorded. |

**Important:** Closing an issue as not planned does not mean the requested work passed. The detailed record is in [Defect Triage Log](DEFECT-TRIAGE-LOG.md).

## 10. Defect retesting

No complete list of confirmed software defects with a matching fix, original failed test and successful retest was available for this report.

For that reason:
- Retest effectiveness is not calculated.
- The seven issues closed as not planned are not counted as fixed defects.
- A code merge or a closed issue is not treated as proof that a defect passed retesting.

## 11. Known limitations

1. The 50 manual test cases do not have individual execution records.
2. The SRS use-case diagram still needs a reviewed update in the PDF.
3. The SDS PDF still needs to be checked against the latest screens and desktop architecture.
4. Clean Windows installation and complete offline desktop use have not been recorded.
5. Physical thermal-printer output has not been recorded.
6. First-time Staff usability has not been tested with a real participant.
7. Frontend response time and sale-to-receipt time have not been measured on the target PC.
8. The 200-sales/day requirement has not been measured.

## 12. Conclusion

The recorded automated backend, frontend and Electron tests passed. Dependency scanning and backend API performance checks also produced recorded results. The Windows installer was published as release v0.1.0 and a local application startup check was successful.

The project still needs the manual acceptance checks listed above before every SRS quality target can be described as passed. This report keeps those limits visible rather than marking untested cases as successful.
