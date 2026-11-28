# Dependency vulnerability review policy

## Automated checks

Two workflows cover the committed runtime dependency sets:

- **Frontend:** `Dependency Security Audit` runs `npm audit --package-lock-only --audit-level=high` against the committed npm lockfile.
- **Backend:** `Backend CI` runs the full Maven test/package lifecycle, then Trivy scans the produced Spring Boot executable JAR for Java-library vulnerabilities. The scan examines the already-resolved libraries packaged in the artifact, avoiding a second Maven Central dependency-resolution pass.
- **Policy regression:** the dependency workflow scans an isolated, intentionally vulnerable Log4j fixture. It passes only when Trivy emits CVE-2021-44228 and returns a non-zero exit code.

The workflows run on relevant pull requests and pushes, weekly on Monday, and manually where configured. The backend audit is part of Backend CI, which is also scheduled, so it does not depend on POM file changes to run.

## Severity and failure policy

- **Blocking threshold:** HIGH and CRITICAL dependency vulnerabilities.
- **Unfixed findings:** are not ignored automatically. A finding is reviewed and either fixed or documented as a formally approved exception.
- **Scanner failure:** an unavailable vulnerability database, missing report, failed package build or incomplete scan is not a clean result.
- **Policy regression:** the isolated Log4Shell fixture must produce a report containing CVE-2021-44228 and a non-zero scan result. The policy-test job fails if it does not.

## Triage procedure

1. Download the backend Trivy report artifact and identify the package, installed version, CVE/GHSA, severity and fixed version.
2. Check whether the affected package is a direct or transitive dependency and whether a fixed compatible version exists.
3. Open/link a GitHub issue and use a focused dependency-update PR.
4. Run backend Maven tests and frontend lint/build tests as appropriate.
5. Re-run the dependency audit and preserve the resulting report.
6. Record accepted exceptions with CVE, dependency, current version, rationale, compensating controls, reviewer and expiry/revisit date. Never suppress a finding without a written record.

## Scanner data and limitations

Trivy supports scanning Java JAR/WAR/PAR/EAR packages and Maven `pom.xml` files. The backend workflow scans the packaged Spring Boot JAR after Maven has resolved and packaged the application dependencies. This avoids a second online Maven metadata-resolution pass during the scan. Trivy still needs its vulnerability database to be available and updated. If Trivy cannot update that database or cannot inspect the packaged artifact, treat the scan as incomplete. Maven Central also applies aggregate traffic limits; Sonatype recommends reducing unnecessary requests and using caching/repository infrastructure when HTTP 429 occurs.

References: [Trivy Java dependency scanning](https://trivy.dev/docs/latest/coverage/language/java/), [Sonatype guidance on Maven Central HTTP 429](https://central.sonatype.org/faq/429-error/), and [Google Cloud guidance for the Maven Central mirror](https://docs.cloud.google.com/docs/buildpacks/java).

## Security and runtime boundaries

- GitHub Actions permissions remain read-only for repository contents.
- No production credentials, customer records or shop database are used by the scanner.
- CI scanning may require internet access to update vulnerability databases.
- The packaged bookstore application remains local/offline at runtime and does not call the scanner or any vulnerability service.
- The intentionally vulnerable fixture is under `security/test-fixtures/`, outside the application source and build context. It must never be added as an app dependency or bundled in the installer.

## Current evidence status

- Frontend npm audit: passed in the first PR validation run.
- Trivy policy test: passed; the controlled fixture produced CVE-2021-44228 and a non-zero scan result.
- Actual packaged backend scan: the initial POM scan was blocked by Maven Central HTTP 429. The scan has been moved to Backend CI after Maven packaging, where Trivy examines the resolved JAR. Check the latest Backend CI run before marking #302 complete.
