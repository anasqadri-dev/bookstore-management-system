# Dependency vulnerability review policy

## Automated checks

The `Dependency Security Audit` workflow runs:
- `npm audit --package-lock-only --audit-level=high` against the committed frontend lockfile.
- Trivy filesystem vulnerability scanning against the backend Maven project, including `pom.xml` and its resolved Maven dependency graph.
- A controlled scanner-policy test using an isolated, intentionally vulnerable Log4j fixture. The fixture is not part of the application build, runtime or installer.

Workflow triggers are dependency-manifest changes, pull requests that change the scanner workflow, a weekly schedule, and manual dispatch. The Maven scan is selected when the Maven manifest or workflow itself changes. npm audit runs for the workflow event.

## Severity and failure policy

- **Blocking threshold:** HIGH and CRITICAL dependency vulnerabilities.
- **Unfixed findings:** are not ignored automatically. A finding is reviewed and either fixed or documented as a formally approved exception.
- **Scanner failure:** an unavailable vulnerability database, missing report, failed dependency resolution or service outage is an incomplete scan, never a clean result.
- **Policy regression:** the isolated Log4Shell fixture must produce a report containing CVE-2021-44228 and a non-zero scan result. The policy-test job fails if it does not.

## Triage procedure

1. Download the backend Trivy report artifact and identify the package, installed version, CVE/GHSA, severity and fixed version.
2. Check whether the affected package is a direct or transitive dependency and whether a fixed compatible version exists.
3. Open/link a GitHub issue and use a focused dependency-update PR.
4. Run backend Maven tests and frontend lint/build tests as appropriate.
5. Re-run the dependency audit and preserve the resulting report.
6. Record accepted exceptions with CVE, dependency, current version, rationale, compensating controls, reviewer and expiry/revisit date. Never suppress a finding without a written record.

## Scanner data and limitations

Trivy's Java scanner reads Maven `pom.xml` files and resolves dependency metadata from local or remote Maven repositories. Its vulnerability database is maintained separately from Maven Central. If Trivy cannot download its vulnerability database or resolve dependencies, treat the scan as incomplete. Trivy does not guarantee that every optional or unsupported Maven scope is analyzed; inspect the report for dependencies it could not resolve.

The earlier OWASP Dependency-Check runs failed when the NVD service returned HTTP 524. Those failures did not prove that the backend had vulnerable dependencies or that it was clean. The current workflow uses Trivy for the Maven graph so it is not solely dependent on that NVD endpoint.

## Security and runtime boundaries

- GitHub Actions permissions remain read-only for repository contents.
- No production credentials, customer records or shop database are used by the scanner.
- CI scanning may require internet access to update scanner databases and resolve Maven package metadata.
- The packaged bookstore application remains local/offline at runtime and does not call the scanner or any vulnerability service.
- The intentionally vulnerable fixture is under `security/test-fixtures/`, outside the application source and build context. It must never be added as an app dependency or bundled in the installer.

## Current evidence status

- Frontend npm audit: passed in the prior release-candidate run.
- Backend Maven vulnerability scanning: earlier OWASP scan incomplete because NVD returned HTTP 524.
- Trivy backend scan and controlled policy test: added in the current PR; final status must be read from its GitHub Actions run before issue #302 is closed.
