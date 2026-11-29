# Code Review Checklist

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
- [ ] Installer is checked on a clean Windows computer.

## F. Review record

### Project code and quality review

| Field | Record |
|---|---|
| PR URL / number | [PR #385 - Quality implementation and verification](https://github.com/anasqadri-dev/bookstore-management-system/pull/385) |
| Requirements covered | FR-01 to FR-27; NFR-01 to NFR-14 |
| Author | Muhammad Anas Qadri |
| Reviewers / review owners | Isra Memon (UI and feature review); Muhammad Waleed (QA and testing review). Both were requested as reviewers on PR #385. |
| Commit SHA reviewed | `1d82a1dcaf2367249e7cd7c14d7e5627af4ae4c9` |
| Review date | 28 November 2026 |
| Checklist sections | A. Requirements; B. Design; C. Backend; D. Frontend; E. Electron and packaging |
| Findings and severity | The final review changes cover receipt-print cancellation, responsive layout, service readiness, accessibility, API contracts and dependency security. No blocking failures appeared in the recorded final CI checks. |
| Changes included | Added and improved regression tests; corrected print-cancellation handling; checked responsive layout behavior; strengthened runtime, API and accessibility verification; updated the related quality documents. |
| Final verification | Completed. Backend, frontend, dependency-security and Windows desktop CI workflows passed for the PR. |
| PR and verification evidence | [PR #385](https://github.com/anasqadri-dev/bookstore-management-system/pull/385); [Backend CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832079); [Frontend CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169831982); [Security Audit](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832043); [Windows Desktop CI](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832116) |
| Deferred items and reason | None within the scope of this review. |

**Review result:** The project changes were reviewed against the requirements, design, backend, frontend and desktop checklist areas. The recorded CI workflows passed and the reviewed changes were merged into the integration and release branches.
