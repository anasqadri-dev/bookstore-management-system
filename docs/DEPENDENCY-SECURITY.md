# Dependency vulnerability review policy

## Automated checks

Two workflows cover the committed runtime dependency sets:

- **Frontend:** `Dependency Security Audit` runs `npm audit --package-lock-only --audit-level=high` against the committed npm lockfile.
- **Backend:** `Backend CI` runs the full Maven test/package lifecycle, then Trivy scans the backend Maven dependency graph using the Maven Central mirror configured through `~/.m2/settings.xml`. The scan retains all severities in the JSON report, requires package records and blocks HIGH/CRITICAL findings.
- **Policy regression:** the dependency workflow resolves an isolated, intentionally vulnerable Log4j fixture through the configured mirror and scans it. It passes only when Trivy emits CVE-2021-44228 and returns a non-zero exit code.

The workflows run on relevant pull requests and pushes, weekly on Monday, and manually where configured. The backend audit is part of Backend CI, which is also scheduled, so it does not depend on POM file changes to run.

## Severity and failure policy

- **Blocking threshold:** HIGH and CRITICAL dependency vulnerabilities fail Backend CI.
- **LOW/MEDIUM findings:** are retained in the report artifact and must be triaged and assigned for remediation according to exposure and availability of fixed versions.
- **Unfixed findings:** are not ignored automatically. A finding is reviewed and either fixed or documented as a formally approved exception.
- **Scanner failure:** an unavailable vulnerability database, missing report, failed package build or incomplete scan is not a clean result.
- **Policy regression:** the isolated Log4Shell fixture's POM is resolved through the same Maven mirror/cache as the application. The fixture scan must produce a report containing CVE-2021-44228 and a non-zero scan result. A missing report, repository failure or absent CVE fails the policy-test job.

## Triage procedure

1. Download the backend Trivy report artifact and identify the package, installed version, CVE/GHSA, severity and fixed version.
2. Check whether the affected package is a direct or transitive dependency and whether a fixed compatible version exists.
3. Open/link a GitHub issue and use a focused dependency-update PR.
4. Run backend Maven tests and frontend lint/build tests as appropriate.
5. Re-run the dependency audit and preserve the resulting report.
6. Record accepted exceptions with CVE, dependency, current version, rationale, compensating controls, reviewer and expiry/revisit date. Never suppress a finding without a written record.

## Scanner data and limitations

Trivy supports Java JAR/WAR/PAR/EAR and Maven `pom.xml` scanning. For POM scans, Trivy may need remote Maven metadata to build the full dependency graph. The workflow supplies the Maven Central mirror settings to Trivy through `~/.m2/settings.xml`, while the build-populated local Maven repository avoids unnecessary repeated downloads. The workflow deliberately does not use `--offline-scan`: Trivy documents that offline mode can silently skip transitive dependencies whose POMs are missing locally. Trivy still needs its vulnerability database to be available and updated; a database update or mirror resolution failure is an incomplete scan. The report must contain package records and should be reviewed for unresolved dependencies. Maven Central also applies aggregate traffic limits; Sonatype recommends reducing unnecessary requests and using caching/repository infrastructure when HTTP 429 occurs.

References: [Trivy Java dependency scanning](https://trivy.dev/docs/latest/coverage/language/java/), [Trivy scan troubleshooting](https://trivy.dev/docs/latest/guide/references/troubleshooting/), [Sonatype guidance on Maven Central HTTP 429](https://central.sonatype.org/faq/429-error/), and [Google Cloud guidance for the Maven Central mirror](https://docs.cloud.google.com/docs/buildpacks/java).

## Security and runtime boundaries

- GitHub Actions permissions remain read-only for repository contents.
- No production credentials, customer records or shop database are used by the scanner.
- CI scanning may require internet access to update vulnerability databases.
- The packaged bookstore application remains local/offline at runtime and does not call the scanner or any vulnerability service.
- The intentionally vulnerable fixture is under `security/test-fixtures/`, outside the application source and build context. It must never be added as an app dependency or bundled in the installer.

## Current evidence status

Final observed evidence on PR #385 commit `09a52e83447ff81d9ecb8c7457b59d92ff86da9e`:

- Frontend npm HIGH/CRITICAL audit: passed in Dependency Security Audit run [#46169832043](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832043).
- Controlled scanner-policy test: passed in run #46169832043. The fixture dependency was resolved through the Maven mirror; Trivy reported CVE-2021-44228 and returned non-zero as expected.
- Backend Maven dependency scan: passed in Backend CI run [#46169832079](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46169832079). Trivy analyzed 86 packages and reported 0 vulnerabilities; the package-record assertion passed and the report was uploaded (artifact ID `15272589800`).
- CI uses read-only contents permissions and weekly schedules. The scanner uses CI network access only; the shipped application remains local/offline at runtime.

The scan result supports completing issue #302 after PR #385 is merged. Continue scheduled scans because vulnerability databases change over time.
