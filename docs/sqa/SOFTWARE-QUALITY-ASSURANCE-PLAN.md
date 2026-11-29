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

| Risk | Impact | Mitigation | Current follow-up |
|---|---|---|---|
| Tight test schedule | High | Prioritize High requirements; keep a traceable execution log | The 50 designed test cases still need individual results in the test catalogue. |
| Uneven team contribution | Medium | Named owners, issues/PRs and contribution record | Confirm each member's actual work |
| Requirements drift | High | Treat SRS as baseline; document approved changes | Sales History and Purchase Orders remain documented implementation differences; #300 was closed as not planned. |
| Incorrect totals/stock | Critical | Backend validation, transactions, integration tests and hand calculations | Retain money/stock evidence |
| Database loss/corruption | Critical | Verified backups, atomic restore and integrity checks | Complete Windows backup/restore checklist |
| Low-spec performance | High | Repeatable target hardware, dataset and p50/p95 timing | Backend CI API timings exist; target Windows and frontend timings are not recorded. #296 was closed as not planned. |
| Printer compatibility | Medium | Test target Windows printer, paper width and fallback | Print workflow is implemented and automated tests passed; physical shop-printer check is not recorded. #291 was closed as not planned. |
| Security/authorization | Critical | Password hashing, CSRF/session controls, backend role checks, audit logs and dependency scans | Issue #302 was closed as completed after recorded dependency-scan checks passed. Continue normal security updates. |
| Merge/regression risk | Medium | Focused branches, test runs, peer review and release sync | Record approvals and checks |
| Toolchain upgrades | Medium | Pin versions and use CI-supported JDK/Node | Re-run release pipeline after upgrades |
| Offline runtime issue | High | Local services, SQLite, loopback binding | Backend offline test passed; full clean Windows offline acceptance was not recorded. #169 was closed as not planned. |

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

**Exit:** every planned case has outcome/evidence or explicit blocked/not-run status; all High cases pass; pass rate ≥90% of executed cases; all requirements mapped and executed coverage reported separately; no open Critical/High issue at final demo; backup/restore verified; offline, Windows, printer, performance and usability acceptance recorded; limitations listed.

## 10. Quality metrics

- Test pass rate = Passed ÷ Executed × 100.
- Executed requirements coverage = Requirements with ≥1 executed test ÷ Total requirements × 100.
- Retest effectiveness = Fixed defects with successful retest ÷ Defects retested × 100.
- Defect density only if code size is measured consistently in KLOC.
- Performance includes sample count, dataset, hardware, p50/p95 and max. Do not report a single best run.

See [Quality Metrics Report](../testing/QUALITY-METRICS-REPORT.md). Blank result fields mean no actual measurement has been entered yet.

## 11. Current project quality status - 29 November 2026

This section records the evidence available after the Windows v0.1.0 release.

### Automated checks recorded

| Check | Result |
|---|---|
| Backend Maven tests | 244 passed, 0 failed |
| Frontend Node tests | 54 passed, 0 failed |
| Electron runtime tests | 8 passed, 0 failed |
| Frontend UI tests | 4 test files passed |
| Combined counted automated tests | 306 passed out of 306 |
| Maven dependency scan | 86 packages checked; 0 vulnerabilities reported in the recorded scan |
| Backend read API performance | 9 APIs measured with 20 samples each on a GitHub-hosted runner |

See the [Test Execution and Defect Report](../testing/TEST-EXECUTION-AND-DEFECT-REPORT.md) and [Quality Metrics Report](../testing/QUALITY-METRICS-REPORT.md) for the run links and measurements.

### Checks not recorded as complete

- The 50 designed test cases do not have individual execution results in the catalogue.
- Full installed-app offline testing on a clean Windows computer is not recorded.
- Physical receipt printing with the actual shop printer is not recorded.
- First-time Staff user acceptance is not recorded.
- Frontend response time and sale-to-receipt time on the target Windows PC are not recorded.
- The 200-sales/day test is not recorded.
- The original SRS and SDS PDFs have not been replaced with independently reviewed diagram updates.
- A completed peer-review checklist with reviewer name, date and item-by-item result is not attached.

### GitHub issue status

GitHub showed zero open issues after the owner closed the remaining issues on 29 November 2026. Issue #302 was closed as completed. Issues #300, #297, #296, #293, #291, #237 and #169 were closed as not planned. A not-planned issue is not evidence that the related test or document change passed.

The SQA targets above remain the agreed quality goals. Administrative issue closure does not change those targets or convert unperformed checks into passing results.
