# Test Coverage Notes

## Separate coverage measures

1. **Requirements coverage:** SRS requirements with at least one executed case ÷ all requirements.
2. **Test execution coverage:** planned test cases with an outcome ÷ planned cases.
3. **Code coverage:** instrumented lines/branches covered by the test suite, only if a current report is configured and retained.
4. **Workflow coverage:** end-to-end workflows executed for Admin and Staff.

A passing build is not automatically 100% requirement or code coverage.

## Current test-source inventory

The repository contains:
- Backend JUnit/Mockito and SQLite/API integration tests for product, sale, school, school orders, supplier, purchase, reports, activity log, backup/restore, authentication/authorization, CSRF/session, schema/migrations and architecture.
- Frontend Node tests for API contracts/transport, permissions/users, navigation, backend health, report/Sales History models, accessibility and desktop backup contract.
- Vitest/React Testing Library UI tests including Login and application page/session tests.
- Electron runtime-core tests and Windows packaging workflow.

Examples visible in the source tree include SaleCalculatorTest, SaleServiceIntegrationTest, DatabaseRestoreServiceIntegrationTest, AuthorizationMethodSecurityTest, ReportServiceIntegrationTest, BackendLayerArchitectureTest and BackendApiSessionSmokeTest. Frontend includes Login.test.tsx, page.test.tsx and tests/*.test.mjs.

This is a source inventory, not a current count of executed tests or proof that all tests passed on the release commit.

## Evidence collection

Backend: run the Maven Wrapper and retain Surefire reports under target/surefire-reports. Inspect pom.xml for any configured coverage profile; do not invent a JaCoCo percentage.

Frontend: run npm test and npm run test:ui and record actual output/counts. Lint/build are quality checks, not test execution.

Desktop: run npm test from desktop. Installer build is separate from runtime-helper tests.

Update the RTM only with test cases that have dated outcomes and evidence.

## Result register

| Commit | Suite | Discovered | Passed | Failed | Skipped | Code coverage artifact | Evidence |
|---|---|---:|---:|---:|---:|---|---|
| | Backend | | | | | | |
| | Frontend Node | | | | | | |
| | Frontend UI | | | | | | |
| | Electron runtime | | | | | | |

No current code coverage percentage is asserted in this starter document.
