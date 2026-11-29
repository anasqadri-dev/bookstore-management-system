# Software Quality Assurance Plan

## 1. Purpose and scope

This plan defines quality objectives, attributes, standards, reviews, risks, testing, responsibilities, defect handling, exit criteria and metrics for the single-store offline-first BMS. The submitted SRS remains the authoritative functional and non-functional baseline.

## 2. Quality objectives

| ID | Objective | Measure / target | Evidence |
|---|---|---|---|
| QO-1 | Every requirement is testable | 100% of FRs and NFRs mapped to at least one case | RTM; executed coverage calculated separately |
| QO-2 | Requirements, design and code are reviewed | Every PR reviewed by a different member; checklists applied | GitHub review record and completed checklist |
| QO-3 | Correct behavior at all test levels | Unit, integration, system and UAT executed; all High cases pass; overall pass rate ≥90% | Test results and evidence |
| QO-4 | Defects are fixed and retested | Defects logged/fixed/retested; no open Critical/High defect at final demo | Issues, fix PRs and retest results |
| QO-5 | Performance meets shop targets | Interactive response ≤3 sec; sale-to-receipt ≤5 sec; 200 sales/day without error | Target-PC measurements and load/volume test |
| QO-6 | Quality claims are evidence-based | Every metric calculated from collected results | Raw run records and calculations in repository |

## 3. Quality attributes

| Attribute | Target / evaluation |
|---|---|
| Performance | NFR-01 to NFR-03: 3-second interactive response, 5-second sale completion, 200 sales/day |
| Accuracy | NFR-04: exact agreement with hand-calculated totals, stock and reports |
| Reliability | NFR-05 to NFR-09: delete confirmation, invalid data rejected, autosave, backup/restore integrity, offline operation |
| Security | NFR-10 to NFR-12: authentication, hashed passwords, server-side role authorization and activity logging |
| Usability | NFR-13 and NFR-14: simple workflow, clear labels and actionable messages |
| Documentation | Reviewed project documents and quick-start instructions maintained in docs |

## 4. Standards and coding conventions

The submitted plan references IEEE 730 (SQA guidance), ISO/IEC 25010 (quality attribute model) and IEEE 29148 (requirements engineering).

- **Java:** classes PascalCase, methods/variables camelCase, constants UPPER_SNAKE_CASE; keep Controller, Service, Repository and Entity responsibilities separate; no business logic in controllers.
- **TypeScript/React:** component files PascalCase, functions/variables camelCase, explicit types, avoid any, retain strict mode.
- **UI:** consistent styles, labels, confirmation patterns, loading/error/empty states, visible keyboard focus and responsive layouts.
- **Database:** follow the existing schema naming convention; SKU unique; stock/minimum stock non-negative; validate prices/quantities at request and service boundaries; schema changes use versioned migrations preserving data.
- **Security:** never store/log plaintext passwords or commit credentials; backend authorization is the security boundary; local backend binds to loopback.
- **Git:** focused branches, issue-linked PRs, meaningful commits, required checks and a different team member's review before merge.

## 5. Review procedure

1. Author links work to requirement IDs and GitHub issue(s).
2. Author adds tests and records commands/results.
3. A different member uses the [Code Review Checklist](CODE-REVIEW-CHECKLIST.md).
4. Reviewer checks scope, security, data correctness, tests, documentation and regression risks.
5. Feedback is addressed and relevant checks rerun.
6. Merge only after review/checks pass; close issues only after evidence verifies acceptance.

## 6. Risk register

| Risk | Impact | Prevention and mitigation | Responsibility |
|---|---|---|---|
| Tight testing schedule | High | Prioritize important requirements and run tests as each module is completed. | Muhammad Waleed |
| Uneven team contribution | Medium | Assign work clearly and use commits and pull requests to record contributions. | Muhammad Anas Qadri |
| Requirements changes | High | Use the approved SRS as the baseline and update related design and test documents when changes are approved. | Muhammad Anas Qadri |
| Incorrect totals or stock | Critical | Validate inputs in the backend, use database transactions and compare results with hand calculations. | Muhammad Waleed |
| Database loss or corruption | Critical | Keep backups, test restore and use database integrity checks. | Muhammad Anas Qadri |
| Slow response on the shop computer | High | Measure important screens and APIs with a repeatable dataset and improve slow operations. | Muhammad Waleed |
| Receipt printer compatibility | Medium | Support 58 mm, 80 mm and A4/PDF layouts and use the Windows print dialog. | Isra Memon |
| Security or access-control errors | Critical | Hash passwords, check roles in the backend, protect local services and run dependency scans. | Muhammad Anas Qadri |
| Merge or regression problems | Medium | Use focused branches, pull requests, automated tests and a second-person review. | Whole team |
| Tool version changes | Medium | Keep Java, Node and package versions controlled and test upgrades before release. | Whole team |
| Offline runtime problems | High | Run the frontend, backend and SQLite database locally and test startup/readiness behavior. | Muhammad Anas Qadri |


## 7. Testing strategy and responsibilities

| Level / activity | Purpose | Responsibility |
|---|---|---|
| Unit | Service rules, calculators, validators, permissions/utilities | Feature developer; Waleed coordinates QA |
| Integration | Controller/service/repository, SQLite, transactions, API/session | Waleed with Anas and Isra |
| System | Complete Admin and Staff workflows | Muhammad Waleed |
| UAT | Actual shop-clerk tasks and business acceptance | Whole team; store representative if available |
| Regression | Re-run impacted cases after fixes | Waleed |
| Review | Requirements/design/code inspection | A different member, not author alone |

Techniques: equivalence partitioning, boundary-value analysis, positive, negative and state-transition tests. See Test Plan, Test Cases and BVA/EP Analysis under docs/testing.

## 8. Defect handling

- Record defect ID, requirement/test, environment/build, steps, expected/actual result, evidence, severity, priority and status in a GitHub issue.
- **Critical:** crash/data loss/corruption or materially incorrect money/stock with serious impact.
- **High:** core feature unavailable or materially incorrect without safe workaround.
- **Medium:** issue with reasonable workaround or limited impact.
- **Low:** cosmetic/text issue without material workflow impact.
- Assign priority separately from severity; do not infer severity from GitHub priority labels.
- Fix via focused branch and reviewed PR; add regression test; retest original case and relevant neighbors.
- Do not close issue until fix is verified.

## 9. Entry and exit criteria

**Entry:** requirement/case known; build and environment recorded; isolated test data ready; services available; expected result clear.

**Exit:** every planned case has outcome/evidence or explicit blocked/not-run status; all High cases pass; pass rate ≥90% of executed cases; all requirements linked to test cases and coverage reported; no open Critical/High issue at final demo; backup/restore verified; offline, Windows, printer, performance and usability acceptance recorded; limitations listed.

## 10. Quality metrics

- Test pass rate = Passed ÷ Executed × 100.
- Executed requirements coverage = Requirements with ≥1 executed test ÷ Total requirements × 100.
- Retest effectiveness = Fixed defects with successful retest ÷ Defects retested × 100.
- Defect density only if code size is measured consistently in KLOC.
- Performance includes sample count, dataset, hardware, p50/p95 and max. Do not report a single best run.

See [Quality Metrics Report](../testing/QUALITY-METRICS-REPORT.md). Blank result fields mean no actual measurement has been entered yet.

## 11. Quality verification results

The latest local test session on 29 November 2026 recorded:

| Quality check | Result |
|---|---|
| Java backend tests | 239 passed |
| Frontend and Electron Node.js tests | 62 passed |
| **Total local tests** | **301 passed, 0 failed** |
| Overall BMS code coverage shown in VS Code | 84.37% |
| GitHub Actions automated tests | 306 passed, 0 failed |
| Maven dependency scan | 86 packages checked; 0 vulnerabilities reported |
| Backend API performance | Nine read APIs measured; all p95 values below 3 seconds |

The complete test breakdown and supporting links are included in the [Test Execution and Defect Report](../testing/TEST-EXECUTION-AND-DEFECT-REPORT.md) and [Software Quality Metrics Report](../testing/QUALITY-METRICS-REPORT.md).
