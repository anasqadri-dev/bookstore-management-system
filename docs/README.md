# Bookstore Management System — Documentation Index

This folder contains the instructor-facing documents and supporting SQE records for CS304, Fall 2026, Sukkur IBA University. The approved Project Proposal, SRS and SDS remain the source of truth. Markdown files supplement them and do not silently change scope.

## Instructor deliverables

| No. | Deliverable | Repository document(s) | Format | Evidence status |
|---:|---|---|---|---|
| 1 | Project Proposal | [Project Proposal.pdf](Project%20Proposal.pdf) | PDF | Original proposal retained; confirm actual schedule and contributions |
| 2 | SRS | [SRS PDF](requirements/Bookstore-Management-System-SRS.pdf), [Functional Requirements Register](requirements/FUNCTIONAL-REQUIREMENTS-REGISTER.md), [Actor Traceability Review](requirements/USE-CASE-ACTOR-TRACEABILITY.md), [Corrected Use-Case Diagram Source](requirements/USE-CASE-ACTOR-DIAGRAM.mmd) | PDF + MD | SRS supplied; actor-diagram correction/review remains open |
| 3 | SDS and GitHub Repository | [SDS PDF](design/Bookstore-Management-System-SDS.pdf), [Implementation Alignment](design/IMPLEMENTATION-ALIGNMENT.md), [Screen/Architecture Alignment](design/SCREEN-AND-ARCHITECTURE-ALIGNMENT.md), [Implemented Architecture Diagram Source](design/IMPLEMENTED-SYSTEM-ARCHITECTURE.mmd) | PDF + MD + source | Source and supplements present; canonical SDS diagram/screen update remains |
| 4 | SQA Plan | [SQA Plan](sqa/SOFTWARE-QUALITY-ASSURANCE-PLAN.md), [Review Checklist](sqa/CODE-REVIEW-CHECKLIST.md) | MD | Markdown working copy prepared from submitted SQA Plan; team review/sign-off pending |
| 5 | Test Plan and Test Cases | [Test Plan](testing/TEST-PLAN.md), [Test Cases](testing/TEST-CASES.md), [RTM](testing/REQUIREMENTS-TRACEABILITY-MATRIX.md), [BVA/EP Analysis](testing/BVA-EP-ANALYSIS.md) | MD | Test design documented; execution must be recorded separately |
| 6 | Test Execution and Defect Report | [Execution/Defect Report](testing/TEST-EXECUTION-AND-DEFECT-REPORT.md), [Triage Log](testing/DEFECT-TRIAGE-LOG.md), [Coverage Notes](testing/COVERAGE-NOTES.md) | MD + evidence | CI evidence recorded where observed; manual acceptance incomplete |
| 7 | Quality Metrics Report | [Quality Metrics Report](testing/QUALITY-METRICS-REPORT.md) | MD | Formulas prepared; measured values must be added from real results |
| 8 | Final Product and Report | [Final Report](FINAL-REPORT.md), [Desktop Guide](../desktop/README.md), [Windows Acceptance](../desktop/WINDOWS-ACCEPTANCE-CHECKLIST.md) | MD + installer/screenshots | App source and build workflow exist; clean-machine acceptance remains |
| 9 | Demonstration and Viva | [Demo and Viva Guide](DEMONSTRATION-AND-VIVA.md) | MD + presentation/evidence | Run-of-show prepared; team must perform the live demonstration |

## Existing supporting records

- [Instructor Requirements PDF](SQE%20Project%20Requirements%20Description.pdf)
- [Receipt Printing Workflow](RECEIPT-PRINTING.md)
- [Dependency Security Policy](DEPENDENCY-SECURITY.md) (Trivy Maven scan, npm audit and controlled scanner-policy test)
- [Performance and Usability Protocol](testing/PERFORMANCE-AND-USABILITY-ACCEPTANCE.md)
- Backend API Contract: ../backend-bookstore-management-system/docs/API-CONTRACT.md
- Database Backup/Restore Guide: ../backend-bookstore-management-system/docs/DATABASE-BACKUP-RESTORE.md
- Backend Test Traceability: ../backend-bookstore-management-system/docs/BACKEND-TEST-TRACEABILITY.md

## Evidence rules

1. Design coverage is not executed coverage.
2. A planned test is not a passed test.
3. CI proves only the workflow steps that actually ran; it does not prove physical printer, offline clean-machine, target-hardware performance or first-time-clerk acceptance.
4. An NVD feed failure is an incomplete vulnerability scan, not proof that dependencies are vulnerable or safe.
5. Do not close issues until acceptance criteria and evidence are reviewed.
