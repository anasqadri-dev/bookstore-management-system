# Code Review Checklist

Use the applicable sections for each change. Record reviewer, PR, commit SHA, review date and deferred items/rationale. Check a box only after doing the review.

## A. Requirements review

- [ ] Each requirement has a unique ID and clear, unambiguous wording.
- [ ] Each requirement can be verified by inspection, analysis, demonstration or test.
- [ ] Functional and non-functional requirements are distinguished.
- [ ] Requirements do not contradict the approved scope or each other.
- [ ] Actors/roles agree with use-case list and functional requirement table.
- [ ] Acceptance criteria are measurable.
- [ ] Every requirement is traced to at least one test.
- [ ] Assumptions, constraints and out-of-scope items are explicit.

## B. Design review

- [ ] Components and screens match the SDS or list an approved deviation.
- [ ] Backend follows Controller → Service → Repository → Entity/data model.
- [ ] No second architecture style is introduced without a design decision.
- [ ] Database entities, keys, relations and migrations preserve the SRS/SDS data model.
- [ ] Transactions protect multi-row sales, order and restore operations.
- [ ] Backend enforces authentication and authorization.
- [ ] Offline, backup/restore, printing and process-failure behaviors are defined.
- [ ] Diagrams are readable and independently reviewed.

## C. Backend code review

- [ ] Controller validates the request and delegates business behavior to service.
- [ ] Service enforces business invariants independently from frontend validation.
- [ ] Repository owns persistence; controller has no SQL/persistence logic.
- [ ] DTOs define the HTTP boundary; entities are not accidentally exposed.
- [ ] Transactions cover sale lines, totals and stock changes atomically.
- [ ] Monetary arithmetic uses exact decimal representation and survives SQLite round trip.
- [ ] Invalid, duplicate, missing, out-of-range and unavailable inputs are rejected.
- [ ] Admin-only actions are protected server-side.
- [ ] Passwords are hashed; secrets and sensitive values are not logged.
- [ ] Error responses are consistent and do not leak stack traces/secrets.
- [ ] Schema changes use versioned migrations and data-preservation tests.
- [ ] Tests cover success, validation, authorization, not-found/conflict and boundaries.

## D. Frontend code review

- [ ] Data comes from supported API; no fake success or hard-coded records are shown.
- [ ] Credentials, CSRF and API response envelope are respected.
- [ ] Loading, empty, offline, error and success states are handled.
- [ ] Forms have associated labels, validation text and accessible focus.
- [ ] Role-aware UI agrees with backend authorization.
- [ ] Tables/forms work at narrow desktop sizes and scaling settings.
- [ ] Loading/disabled states prevent duplicate submissions.
- [ ] Destructive actions require confirmation.
- [ ] API/model/component changes have regression tests.
- [ ] No unsupported Settings control or misleading persistence claim is shown.

## E. Electron and packaging review

- [ ] Context isolation and sandbox are enabled; Node integration remains disabled.
- [ ] Preload exposes only necessary capabilities.
- [ ] Navigation/new windows are restricted to trusted local renderer origin.
- [ ] Backend and frontend start in correct order with readiness checks.
- [ ] Backend listens on loopback only.
- [ ] SQLite and backups are stored outside installer directory and survive upgrades.
- [ ] Child processes are stopped on exit and unexpected termination is surfaced.
- [ ] Print/backup IPC validates renderer origin and input.
- [ ] Packaged app includes compatible Java runtime and standalone frontend.
- [ ] Installer is checked on clean Windows; CI artifact alone is not physical acceptance.

## F. PR review record

| Field | Record |
|---|---|
| PR URL / number | |
| Issue(s) and requirement IDs | |
| Author | |
| Reviewer (different member) | |
| Commit SHA reviewed | |
| Tests/checks inspected | |
| Checklist section(s) | |
| Findings and severity | |
| Re-review required? | |
| Approval date / review URL | |

**Review state:** pending until another team member completes this record and submits a real GitHub review.
