# Defect Triage Log

## 1. Purpose

This log records defects found during development, how important they were, and how the team corrected and checked them.

## 2. Resolved defect record

| Defect ID | Defect description | Related area | Severity | Priority | Correction made | Verification |
|---|---|---|---|---|---|---|
| DEF-01 | Dashboard cards and tables could become difficult to view in narrower desktop windows. | Dashboard and responsive layout | Medium | High | Improved navigation sizing, content width and table overflow handling. | Responsive-shell regression test passed in frontend CI. |
| DEF-02 | Cancelling the receipt print dialog needed clear handling so the sale stayed saved and was not submitted again. | POS receipt printing | Medium | Medium | Added print-cancellation handling in the Electron print workflow. | Desktop print behavior tests passed. |
| DEF-03 | Desktop startup and shutdown needed reliable handling when a local service was slow or stopped unexpectedly. | Electron runtime | Medium | High | Added service-readiness checks, timeout handling and child-process shutdown handling. | All 8 runtime-core tests passed. |

## 3. Severity and priority

**Severity** means how much the defect affects the application.

| Severity | Simple meaning |
|---|---|
| Critical | The app crashes, data is lost, or money/stock figures become seriously wrong. |
| High | An important feature does not work and there is no easy workaround. |
| Medium | A feature has a problem, but there is a way to continue. |
| Low | A small text or appearance problem. |

**Priority** means how soon the team should correct the defect. High priority items are handled first.

## 4. Simple defect-handling steps

1. Write down what was being done when the problem happened.
2. Write what should have happened and what actually happened.
3. Save a screenshot or test result.
4. Record the defect ID and the part of the application affected.
5. Give the defect a severity and priority.
6. Correct it and add a test to prevent the same problem from returning.
7. Run the test again and save the result.
8. Record the final correction and verification.

## 5. Summary

The recorded corrections improved the dashboard layout, receipt-print handling and desktop runtime behavior. The related automated regression tests passed.
