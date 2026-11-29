# Code Review Checklist

Use the relevant sections for each change. Record the reviewer, PR, commit SHA, review date and any item that was not done. Check a box only after the review has actually taken place.

**Current status - 29 November 2026:** This file is a review form, not a completed review record. Its boxes are intentionally blank because no completed checklist with reviewer name/date and item-by-item results is recorded here. Successful CI checks show that automated checks passed; they do not prove that another group member completed a peer review. Do not tick boxes or invent reviewer names to make the form look complete. The GitHub review records checked for PRs #385, #384, #382 and #376 had no submitted review entries at the time of this audit.

## A. Requirements review

- [ ] Each requirement has a unique ID and clear, unambiguous wording.
- [ ] Each requirement can be checked by inspection, analysis, demonstration or test.
- [ ] Functional and non-functional requirements are distinguished.
- [ ] Requirements do not conflict with the approved scope or each other.
- [ ] Actors/roles agree with the use-case list and functional requirement table.
- [ ] Acceptance criteria are measurable.
- [ ] Every requirement is linked to at least one planned test.
- [ ] Assumptions, limits and out-of-scope items are clear.

## B. Design review

- [ ] Components and screens match the SDS or list an approved difference.
- [ ] Backend follows Controller -> Service -> Repository -> Entity/data model.
- [ ] The design uses one clear backend architecture style.
- [ ] Database tables, keys, relations and migrations match the SRS/SDS data needs.
- [ ] Transactions protect multi-row sales, orders and restore operations.
- [ ] Backend checks login and user permissions.
- [ ] Offline use, backup/restore, printing and process-failure behavior are described.
- [ ] Diagrams are readable and independently reviewed.

## C. Backend code review

- [ ] Controller checks the request and passes business work to the service.
- [ ] Service checks business rules, not only the frontend.
- [ ] Repository handles database access; controller has no SQL/persistence logic.
- [ ] DTOs define the API request/response data.
- [ ] Transactions cover sale items, totals and stock changes together.
- [ ] Money values use exact decimal handling and survive SQLite save/read.
- [ ] Invalid, duplicate, missing, out-of-range and unavailable inputs are rejected.
- [ ] Admin-only actions are protected by the backend.
- [ ] Passwords are hashed; secrets and sensitive values are not logged.
- [ ] Error responses are clear and do not expose private technical details.
- [ ] Database changes use versioned migrations and data-preservation tests.
- [ ] Tests cover valid input, invalid input, permissions, missing records and boundaries.

## D. Frontend code review

- [ ] Data comes from the API; the screen does not show fake success or made-up records.
- [ ] Login credentials, CSRF and API response handling are correct.
- [ ] Loading, empty, offline, error and success states are handled.
- [ ] Forms have clear labels, validation messages and keyboard focus.
- [ ] Screen permissions agree with backend permissions.
- [ ] Tables and forms remain usable at smaller window sizes.
- [ ] Loading/disabled states prevent accidental duplicate submissions.
- [ ] Delete actions ask for confirmation.
- [ ] API/model/component changes have regression tests.
- [ ] No unsupported Settings option or false save message is shown.

## E. Electron and packaging review

- [ ] Context isolation and sandbox are enabled; Node integration is disabled.
- [ ] Preload exposes only the functions the screen needs.
- [ ] Navigation and new windows are restricted to the local app.
- [ ] Backend and frontend start in the correct order with readiness checks.
- [ ] Backend listens only on the local computer.
- [ ] SQLite and backups are stored outside the install folder.
- [ ] Child processes stop when the app closes; unexpected exits are handled.
- [ ] Print/backup requests check the calling screen and input.
- [ ] Packaged app includes the Java runtime and standalone frontend.
- [ ] Installer is checked on a clean Windows computer; CI packaging alone is not a clean-PC test.

## F. Review record

Fill this section for each review. Do not copy one approval into several PRs.

| Field | Record |
|---|---|
| PR URL / number | |
| Issue(s) and requirement IDs | |
| Author | |
| Reviewer (different team member) | |
| Commit SHA reviewed | |
| Review date | |
| Checklist sections reviewed | |
| Findings and severity | |
| Changes requested | |
| Re-review completed? | |
| Approval URL / evidence | |
| Deferred items and reason | |

**Review result:** pending until a different team member completes the checklist and the review evidence is saved.
