# Defect Triage Log

**Project:** Bookstore Management System  
**Course:** CS304 - Software Quality Engineering  
**Updated:** 29 November 2026

## 1. Purpose

This file records problems and quality tasks that needed attention. It shows what was checked, the importance of the work, and the final GitHub issue status.

**Important:** Not every item below is a confirmed software defect. Some items are checks that need a real user, printer, or shop computer. A GitHub issue closed as **not planned** does not mean the work passed or the problem was fixed.

## 2. Issue and problem record

| GitHub issue | Problem or task | Related requirement | What the available evidence shows | Severity | Priority | GitHub status |
|---|---|---|---|---|---|---|
| #302 | Add automatic dependency security checks | SQA QO-6 | The Maven scan checked 86 packages and reported 0 vulnerabilities. The npm audit and the controlled scanner test also passed. | Not a product defect | Medium | Closed - completed |
| #300 | Update the design document to match the screens in the app | Deliverable 3 | The app has separate Sales History and Purchase Orders screens. The original SDS PDF has not been replaced with a reviewed updated version. | Not rated - document task | Medium | Closed - not planned |
| #297 | Ask a first-time Staff user to complete normal tasks | NFR-13, TC-49 | No real first-time user session or observation record is available. Automated tests are not a replacement for this user test. | Not rated - user test pending | Medium | Closed - not planned |
| #296 | Measure response time on the shop computer | NFR-01, TC-39 | Backend API timings were collected on a GitHub runner. The frontend and low-spec Windows shop computer were not measured. | Not rated - performance check pending | Medium | Closed - not planned |
| #293 | Make the SRS use-case diagram easier to read | FR-04 to FR-06, UC-03 to UC-05 | The actor list gives product add, update and delete to Admin. The lines in the original SRS diagram are crowded and should be reviewed. The PDF was not replaced with a reviewed diagram. | Not rated - document task | Medium | Closed - not planned |
| #291 | Check receipt printing on the real shop printer | FR-14, FR-27, TC-38 | The app has saved-receipt printing and 58 mm, 80 mm and A4/PDF layouts. A physical test with the shop printer was not recorded. | Not rated - hardware check pending | High | Closed - not planned |
| #237 | Check the app on narrow windows and Windows display scaling | Usability | Responsive layout checks are included in automated tests. Actual Windows checks at 100%, 125% and 150% scaling were not recorded. | Not rated - display check pending | Medium | Closed - not planned |
| #169 | Check the installed desktop app without internet | NFR-09, TC-45 | An automated backend offline workflow test passed. A clean Windows installation with the internet disconnected was not recorded. | Not rated - desktop check pending | No priority label | Closed - not planned |

## 3. What severity and priority mean

**Severity** means how serious a confirmed software problem is.

| Severity | Simple meaning |
|---|---|
| Critical | The app crashes, data is lost, or money/stock figures become seriously wrong. |
| High | An important feature does not work and there is no easy workaround. |
| Medium | A feature has a problem, but there is a way to continue. |
| Low | A small text or appearance problem. |

**Priority** means how soon the team should work on an item. High priority means it should be handled sooner.

The issues in Section 2 are mainly documentation or acceptance tasks. They do not have a confirmed software failure and therefore do not receive an invented severity.

## 4. Meaning of the final issue statuses

- **Closed - completed:** the requested work was completed and supporting evidence was recorded. This applies to #302.
- **Closed - not planned:** the team chose not to continue that task under the issue. It does not mean the test passed or the document/device check was completed.

On 29 November 2026, GitHub showed zero open issues for this repository. Seven of the eight issues in this log were closed as not planned. The remaining work is still described above so the project report does not hide it.

## 5. Simple defect-handling steps

When a real software problem is found:

1. Write down what was being done when the problem happened.
2. Write what should have happened and what actually happened.
3. Save a screenshot or test result if possible.
4. Create a GitHub issue and link the related requirement or test case.
5. Give the problem a severity and priority.
6. Fix it through a reviewed code change.
7. Run the same test again and record the result.
8. Close it as fixed only when the test passes. If it still fails, keep it open.

**Final note:** This log records the current issue history. It does not say that the seven not-planned checks were passed.
