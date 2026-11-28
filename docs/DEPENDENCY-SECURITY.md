# Dependency vulnerability review policy

## Automated checks

Two workflows cover the committed runtime dependency sets:

- **Frontend:** `Dependency Security Audit` runs `npm audit --package-lock-only --audit-level=high` against the committed npm lockfile.
- **Backend:** `Backend CI` runs the full Maven test/package lifecycle, then Trivy scans the produced Spring Boot executable JAR for Java-library vulnerabilities. The scan examines the already-resolved libraries packaged in the artifact, avoiding a second Maven Central dependency-resolution pass.
- **Policy regression:** the dependency workflow scans an isolated, intentionally vulnerable Log4j fixture. It passes only when Trivy emits CVE-2021-44228 and returns a non-zero exit code.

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

- Frontend npm audit: passed on PR #385 validation commit `160836ae8ea6498c241c724b5c17ce12f2cf451d`.
- Trivy policy test: prior successful runs passed; the most recent run failed because the fixture's direct Maven Central lookup returned HTTP 429 and no report was produced. The fixture setup now pre-resolves the dependency through the mirror and shares `~/.m2/settings.xml` with Trivy; re-check the latest run before closing #302.
- Actual backend scan: Backend CI run #46167250074 passed Maven packaging, offline POM scan and non-empty package-record assertion; however, Trivy documentation warns that offline mode can omit uncached transitive POMs. The current workflow change removes offline mode, supplies the Maven mirror through `~/.m2/settings.xml`, retains all severity levels and explicitly blocks HIGH/CRITICAL findings while exposing counts in CI logs. Re-check the latest run after the workflow update before closing #302.
