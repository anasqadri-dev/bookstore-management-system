# Requirements Traceability Matrix (RTM)

**Baseline:** BMS SRS FR-01–FR-27 and NFR-01–NFR-14. This matrix maps planned cases. Mapping does not mean execution.

| Requirement | Planned test cases |
|---|---|
| FR-01 | TC-01, TC-02 |
| FR-02 | TC-03, TC-04 |
| FR-03 | TC-05 |
| FR-04 | TC-06, TC-07 |
| FR-05 | TC-08 |
| FR-06 | TC-09, TC-10 |
| FR-07 | TC-11, TC-12 |
| FR-08 | TC-13 |
| FR-09 | TC-14, TC-15 |
| FR-10 | TC-16, TC-17 |
| FR-11 | TC-18, TC-19 |
| FR-12 | TC-20, TC-21 |
| FR-13 | TC-22 |
| FR-14 | TC-23, TC-38 |
| FR-15 | TC-24, TC-25 |
| FR-16 | TC-26, TC-27 |
| FR-17 | TC-28 |
| FR-18 | TC-29 |
| FR-19 | TC-30 |
| FR-20 | TC-31 |
| FR-21 | TC-32 |
| FR-22 | TC-33 |
| FR-23 | TC-34 |
| FR-24 | TC-35 |
| FR-25 | TC-36, TC-37 |
| FR-26 | TC-37 |
| FR-27 | TC-38 |
| NFR-01 | TC-39 |
| NFR-02 | TC-40 |
| NFR-03 | TC-41 |
| NFR-04 | TC-20, TC-21, TC-22, TC-33, TC-34, TC-42 |
| NFR-05 | TC-09, TC-10 |
| NFR-06 | TC-07, TC-25, TC-27, TC-43 |
| NFR-07 | TC-16, TC-26, TC-44 |
| NFR-08 | TC-36, TC-37 |
| NFR-09 | TC-45 |
| NFR-10 | TC-01, TC-02, TC-46 |
| NFR-11 | TC-03, TC-04, TC-47 |
| NFR-12 | TC-48 |
| NFR-13 | TC-49 |
| NFR-14 | TC-02, TC-50 |

## Coverage definitions

- Design coverage = requirements with at least one mapped case ÷ total requirements × 100.
- Executed requirements coverage = requirements with at least one executed case (Pass or Fail, with evidence) ÷ total requirements × 100.
- Not run and Blocked do not count as executed.
- Failed but executed cases count as tested coverage; they do not count as passed requirements.
- Report FRs (27), NFRs (14), and combined (41) denominators separately.

## Review checklist

- [ ] Every SRS requirement ID appears in this matrix.
- [ ] Mappings agree with the source SRS and acceptance criteria.
- [ ] Added UI features (e.g. Sales History) are not silently represented as original SRS requirements.
- [ ] Executed case IDs have dated evidence and build commit.
- [ ] Executed coverage is recalculated after each test cycle.
