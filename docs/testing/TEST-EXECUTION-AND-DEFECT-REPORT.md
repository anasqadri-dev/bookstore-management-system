# Test Execution and Defect Report

**Reporting rule:** This separates verified CI workflow observations from manual acceptance. It does not claim that all 50 test cases have run.

## 1. Latest known CI evidence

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
