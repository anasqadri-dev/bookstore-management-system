# Defect Triage Log

Use this record during team triage. Severity describes impact; priority describes scheduling.

| Date | GitHub issue | Requirement / test | Reproduction evidence | Severity | Priority label | Owner | Decision / next action | Status |
|---|---|---|---|---|---|---|---|---|
| | #302 | Dependency scan / QO-6 | NVD HTTP 524 in Maven audit; vulnerability not confirmed | TBD | Medium | | Re-run Maven scan after NVD recovery | Open |
| | #300 | SDS screen map/architecture | Source-to-screen review required | TBD | Medium | | Approve Sales History/Purchase Orders scope, update SDS PDF | Open |
| | #297 | NFR-13 / TC-49 | Real first-time user session not recorded | TBD | Medium | | Run anonymized Staff usability test | Open |
| | #296 | NFR-01 / TC-39 | Target PC measurements not recorded | TBD | Medium | | Execute response-time protocol | Open |
| | #293 | SRS actor links / FR-04–FR-06 | Diagram inconsistency documented in issue | TBD | Medium | | Correct canonical SRS diagram and get independent review | Open |
| | #291 | FR-14/FR-27 / TC-38 | Physical printer test not recorded | TBD | High | | Test actual printer and save output evidence | Open |
| | #237 | UI usability | Windows scaling/narrow-window acceptance pending | TBD | Medium | | Test 100/125/150% scaling and narrow screens | Open |
| | #169 | NFR-09 / TC-45 | Clean Windows offline run not recorded | TBD | Not assigned | | Disconnect internet and test core workflows | Open |

## Triage process

1. Confirm reproduction and exact environment/build.
2. Record expected/actual behavior and affected requirement/test.
3. Assign severity and priority separately.
4. Choose fix, workaround, approved deferral, duplicate or not-a-defect.
5. Link fix PR and regression case.
6. Verify the fix before closing the issue.
