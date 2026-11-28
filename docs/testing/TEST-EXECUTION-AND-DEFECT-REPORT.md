# Test Execution and Defect Report

**Reporting rule:** This separates verified CI workflow observations from manual acceptance. It does not claim that all 50 test cases have run.

## 0. Latest PR #385 verification — 2026-11-28

**Validated commit:** `160836ae8ea6498c241c724b5c17ce12f2cf451d`  
**PR:** [#385](https://github.com/anasqadri-dev/bookstore-management-system/pull/385)

| Stream | Run | Result | What actually passed |
|---|---|---|---|
| Backend CI | [46167250074](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46167250074) | Pass | `mvnw clean package`, complete Maven test suite, Trivy Maven POM scan using populated local repository, non-empty Trivy package-record assertion, report artifact upload |
| Frontend CI | [46167250066](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46167250066) | Pass | Frontend unit/contract tests, receipt printing component tests, print cancellation/failure cases, responsive-shell regression, UI/session tests, ESLint and production build |
| Dependency Security Audit | [46167250071](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46167250071) | Pass | npm HIGH/CRITICAL audit and controlled Log4Shell scanner-policy test |
| Windows Desktop CI | [46167250104](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46167250104) | Pass | Standalone frontend, Maven backend package/tests, bundled Java runtime, Electron dependency audit, desktop process/security tests, NSIS installer build and upload |

### Security interpretation

The Trivy scan runs with `severity: HIGH,CRITICAL` and `exit-code: 1`. It completed successfully, and a subsequent JSON assertion verified that package records were actually analyzed (the earlier metadata-only JAR scan is not used). Therefore this run reported no HIGH or CRITICAL Maven dependency finding under the configured Trivy scan and database. Lower-severity findings, unsupported/unresolved dependency metadata and scanner database completeness still need ordinary report triage; do not interpret the thresholded pass as proof of zero vulnerabilities of all severities.

The report artifact is [available from Backend CI #46167250074](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46167250074). Artifact ID: `15271568759`; size 5,571 bytes. The controlled Log4Shell fixture test verifies that the scanner exits non-zero and reports CVE-2021-44228 on a known vulnerable fixture.

### Performance measurements from the same backend run

The performance suite recorded 20 samples for each of nine read APIs against 200 local fixture records. Full p50/p95/min/max values are recorded in [PERFORMANCE-AND-USABILITY-ACCEPTANCE.md](PERFORMANCE-AND-USABILITY-ACCEPTANCE.md) and [QUALITY-METRICS-REPORT.md](QUALITY-METRICS-REPORT.md). The slowest observed API p95 was Purchase Orders at 99 ms on the GitHub-hosted runner. This is not target-Windows hardware or frontend interaction evidence.

### Windows package

Artifact `bookstore-management-system-windows` was uploaded by [Windows Desktop CI #46167250104](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46167250104). Artifact ID: `15271234908`, size approximately 204 MB, SHA-256 `8ddc5151357ff3b8ef07d69eb88e6f7a51228a096744398d9d5f7a8de9bbb862`. The CI build is successful; physical clean-PC, upgrade/uninstall, offline, printer and data-persistence acceptance remain unperformed.

## 1. Historical CI evidence

| Stream | Workflow / commit | Observed status | What it establishes |
|---|---|---|---|
| Frontend CI for release PR #384 | [Run 46160960886](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46160960886), commit fff7412a4b3e1fd52170adf5a5e099afafb67c49 | Success | Configured frontend tests, lint and production build completed for the release candidate |
| Windows Desktop CI for release PR #384 | [Run 46160960758](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46160960758), commit fff7412a4b3e1fd52170adf5a5e099afafb67c49 | Success | Backend Maven tests, Next standalone build, bundled Java runtime, Electron dependency audit/runtime tests, NSIS installer build and artifact upload completed; clean-machine testing remains separate |
| Earlier Frontend CI | [Run 46159632038](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46159632038), commit 15e0f5937187acaee2958d4e1085617587a1c844 | Success | Earlier frontend pipeline passed after PR #381 |
| Frontend CI for PR #381 head | [Run 43624827249](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/43624827249), head 358d65c6b1253ae2a5d9f3c6e621a2bfbb321aab | Success | Frontend workflow passed for the PR head |
| Windows Desktop CI for PR #381 head | [Run 43624827235](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/43624827235), same PR head | Success | Desktop CI passed for PR head; does not prove physical printer/offline acceptance |
| Dependency Security Audit for PR #380 | [Run 43604549678](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/43604549678) | Failed/incomplete | npm audit and detector passed; Maven scanner stopped when NVD returned HTTP 524 during feed update, then reported no documents |
| Windows installer artifact | [Run 46160960758](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46160960758), artifact `bookstore-management-system-windows` | Uploaded successfully | ZIP artifact SHA-256: `219948e1a3d01e3a92d87c85150425330a54e48d7ae139acf2a839737163cb5e`; artifact expires 2026-12-12 |

After PR #380 merged, Dependency Security Audit push run [46160008960](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46160008960) reported overall success but skipped Maven because the push detector referenced the nonexistent GITHUB_EVENT_BEFORE environment variable. PR [#383](https://github.com/anasqadri-dev/bookstore-management-system/pull/383) corrected this by reading the push event's before SHA from GITHUB_EVENT_PATH. The corrected detector is verified: push run [46160900816](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46160900816) and release-PR audit run [46160960851](https://github.com/anasqadri-dev/bookstore-management-system/actions/runs/46160960851) both ran the detector and npm audit successfully and selected the Maven scan. However, push run #46160900816 failed during NVD data refresh with HTTP 524 and `NoDataException: No documents exist`; Dependency-Check warned that the local cache may omit recent vulnerabilities. This is an incomplete scan, not a confirmed vulnerability and not a clean result. The Maven scan in run #46160960851 was still running when this report was last updated. Issue #302 remains open.

## 2. Manual execution register

| Case / suite | Commit | Date | Tester | Outcome | Evidence | Defect |
|---|---|---|---|---|---|---|
| TC-01–TC-50 | | | | Not run until individually recorded | | |
| Backend Maven tests | fff7412a4b3e1fd52170adf5a5e099afafb67c49 | 2026-11-28 | GitHub Actions | Pass | Windows Desktop CI #46160960758 (`mvnw clean package`) | |
| Frontend Node tests | fff7412a4b3e1fd52170adf5a5e099afafb67c49 | 2026-11-28 | GitHub Actions | Pass | Frontend CI #46160960886 (`npm test`) | |
| Frontend UI tests | fff7412a4b3e1fd52170adf5a5e099afafb67c49 | 2026-11-28 | GitHub Actions | Pass | Frontend CI #46160960886 (`npm run test:ui`) | |
| Frontend lint/build | fff7412a4b3e1fd52170adf5a5e099afafb67c49 | 2026-11-28 | GitHub Actions | Pass | Frontend CI #46160960886 (`npm run lint`, `npm run build`) | |
| Electron runtime tests | fff7412a4b3e1fd52170adf5a5e099afafb67c49 | 2026-11-28 | GitHub Actions | Pass | Windows Desktop CI #46160960758 (`npm test` in `desktop/`) | |
| Clean Windows installer | | | | Not run / evidence needed | | |
| Offline core workflow | | | | Not run / evidence needed | | |
| Physical printer | | | | Not run / target printer needed | | |
| First-time Clerk usability | | | | Not run / participant needed | | |
| Target-PC performance | | | | Not run / target PC needed | | |

## 3. Open issues and known gaps

GitHub priority labels are copied only where present. Severity is deliberately TBD until impact and reproduction are confirmed; do not infer severity from priority.

| Issue | Current gap | Priority label | Severity | Status | Next evidence/action |
|---|---|---|---|---|---|
| #302 | Dependency vulnerability scanning | Medium | TBD | Open | Successful Maven Dependency-Check run after NVD recovery |
| #300 | SDS screen/architecture alignment | Medium | TBD | Open | Scope decision, canonical SDS PDF update and second-member walkthrough |
| #297 | First-time clerk usability | Medium | TBD | Open | Anonymized moderator-free Staff test and observer record |
| #296 | Three-second response measurements | Medium | TBD | Open | Target-PC p50/p95 across required UI/API actions |
| #293 | SRS actor/use-case diagram | Medium | TBD | Open | Correct Admin-only FR-04–FR-06 associations in canonical PDF and review |
| #291 | Real receipt printer acceptance | High | TBD | Open | Physical Windows printer test, model, paper width and output evidence |
| #237 | Responsive display/scaling acceptance | Medium | TBD | Open | Verify narrow windows and 100/125/150% display scaling on Windows |
| #169 | Offline workflow verification | No priority label listed | TBD | Open | Clean Windows install with internet disconnected and core workflows executed |

## 4. Severity definitions

- **Critical:** crash, data loss/corruption, or materially incorrect money/stock with serious impact.
- **High:** core feature unavailable or materially incorrect without safe workaround.
- **Medium:** defect with a reasonable workaround or limited impact.
- **Low:** cosmetic/text issue without material workflow impact.

Priority is scheduling, separate from severity.

## 5. Retest record

| Defect | Fix PR | Fix commit | Original failing case | Retest date | Retest result | Regression cases | Evidence |
|---|---|---|---|---|---|---|---|
| | | | | | | | |

## 6. Known limitations

- Canonical SRS use-case and SDS screen/architecture diagrams need reviewed PDF updates; Markdown supplements do not replace them.
- Target Windows clean-install/offline, upgrade/uninstall, and local data persistence need manual acceptance.
- Actual printer selection/output needs the bookstore printer.
- Performance needs the specified low-spec target hardware; CI runner timing is not equivalent.
- First-time-clerk usability requires a real anonymized participant.
- NVD HTTP 524 means the Maven scan is incomplete, not a clean security result.
- Sales History and separate Purchase Orders navigation require formal scope/SDS alignment.
