# GitHub Collaboration and Release Workflow

Repository branches: `main` is the release/default branch; `develop` is the integration branch.

## 1. Branch naming

Use the branch names listed in the submitted SQA Plan:

- `main` - stable release branch.
- `develop` - integration branch.
- `feature/<short-name>` - new feature work.
- `bugfix/<short-name>` - bug fixes.
- `test/<short-name>` - test work.
- `docs/<short-name>` - documentation work.

Branch names and commit message prefixes are different. The project uses commit prefixes such as `feat:`, `fix:`, `test:`, `docs:`, `refactor:`, `style:` and `chore:`.

Some older branches in the repository use earlier prefixes such as `feat/`, `fix/`, `integration/`, `release/` and `chore/`. These are part of the project history. For new work, follow the SQA Plan names above.

## 2. Issue-first workflow

1. Search for an existing issue before creating a duplicate.
2. Record the objective, background, requirement IDs, acceptance criteria and test expectations.
3. Assign an owner/workstream.
4. Create a focused branch from `develop`.
5. Commit related changes with a clear commit prefix.
6. Open a pull request (PR) targeting `develop`; reference the issue and list the test commands/results.
7. Request review from a different team member.
8. Address feedback, rerun checks and obtain an actual approval.
9. Merge and verify the merge commit. Close an issue as completed only after its acceptance evidence exists.

An issue closed as **not planned** means the team chose not to continue that item. It does not mean that its test passed or that its work was completed.

## 3. Release synchronization

- Promote reviewed `develop` to `main` through a merge-preserving PR.
- Compare `main` and `develop` before release.
- Confirm no main-only commits will be lost.
- Inspect changed files, CI checks, security scan and desktop build.
- Do not merge every remaining branch merely because it exists. Stale feature/integration/release branches may be superseded or contain incomplete work.
- Preserve commit and PR history as evidence of group work.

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

## 5. Current repository note - 29 November 2026

The published Windows release is [v0.1.0](https://github.com/anasqadri-dev/bookstore-management-system/releases/tag/v0.1.0). GitHub showed zero open issues after the owner closed the remaining issues. Issue #302 was closed as completed. Issues #300, #297, #296, #293, #291, #237 and #169 were closed as not planned. Their outstanding document/device/user acceptance checks must still be described as limitations; closing them did not make those checks pass.
