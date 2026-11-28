# GitHub Collaboration and Release Workflow

Repository branches: main is the release/default branch; develop is the integration branch. Feature, fix, test, docs, chore and release work uses focused branches.

## 1. Branch naming

Examples: feat/<short-feature>, fix/<short-bug>, test/<short-test>, docs/<short-doc>, chore/<short-task>, release/<short-release>.

## 2. Issue-first workflow

1. Search for an existing issue before creating a duplicate.
2. Record objective, background, requirement IDs, acceptance criteria and test expectations.
3. Assign owner/workstream.
4. Create a focused branch from develop.
5. Commit related changes with clear prefixes: feat, fix, test, docs, refactor, style or chore.
6. Open a PR targeting develop; reference issue and list test commands/results.
7. Request review from a different team member.
8. Address feedback, rerun checks and obtain an actual approval.
9. Merge; verify merge commit; close issue only after acceptance evidence exists.

## 3. Release synchronization

- Promote reviewed develop to main through a merge-preserving PR.
- Compare main and develop before release.
- Confirm no main-only commits will be lost.
- Inspect changed files, CI checks, security scan and desktop build.
- Do not merge every remaining branch merely because it exists. Stale feature/integration/release branches may be superseded or contain incomplete work.
- Do not delete historical contributor branches automatically.

## 4. PR checklist

- [ ] Linked issue and requirement IDs.
- [ ] Clear summary and scope boundaries.
- [ ] Tests and exact commands/results.
- [ ] Screenshots for UI changes.
- [ ] Security, validation and persistence impact.
- [ ] API/docs/SRS/SDS alignment.
- [ ] No secrets, database files or build outputs.
- [ ] Second-member review submitted.
- [ ] CI checks pass or incomplete external check explained.
- [ ] Acceptance criteria verified before issue closure.

## 5. Audit evidence

Keep issue links, PR URLs, review records, CI links, commit SHAs, screenshots and test outputs. An open branch is not completed work. A merged PR is not proof of physical/UAT acceptance.
