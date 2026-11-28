# Final Demonstration and Viva Guide

This guide supports instructor Deliverable 9. Rehearse against the release candidate and non-production data.

## 1. Suggested demonstration sequence

1. **Problem/scope:** Qadri Book Store manual operations, single-store/offline objective and excluded features.
2. **Architecture:** Electron, Next.js UI, Spring Boot REST API, four-layer Controller → Service → Repository → Entity design and local SQLite.
3. **First-run/security:** one-time Admin provisioning, login/logout, Staff restrictions and backend role authorization. Never display actual passwords.
4. **Inventory:** add or search a test product; show SKU, stock and low-stock behavior.
5. **POS:** sell multiple items for cash; show calculated total, stock decrement and saved receipt retrieval.
6. **School/supplier/purchasing:** register school, create order/quotation; show supplier, purchase order and goods received if verified.
7. **Reports/admin:** sales/inventory reports, Staff accounts and backup/restore.
8. **SQE evidence:** demonstrate positive, negative, boundary and authorization tests; show issue, fix PR and retest.
9. **Metrics:** explain pass rate, executed requirement coverage and retest effectiveness with actual denominators and evidence.
10. **Limitations:** honestly state any physical, usability or performance acceptance items still open.

## 2. Good cases to demonstrate

| Demonstration | Test case | Requirement |
|---|---|---|
| Valid login | TC-01 | FR-01 |
| Staff blocked from Admin endpoint | TC-03 / TC-47 | FR-02 / NFR-11 |
| Reject duplicate SKU | TC-07 | FR-04 / NFR-06 |
| Low-stock threshold | TC-14 / TC-15 | FR-09 |
| Reject sale above stock | TC-19 | FR-11 |
| Hand-calculated total | TC-20 | FR-12 / NFR-04 |
| Stock update after sale | TC-22 | FR-13 |
| Restore known backup | TC-37 | FR-26 / NFR-08 |
| Offline use | TC-45 | NFR-09 |
| Activity logging | TC-48 | NFR-12 |

Only call a case passed if it has actually run on the demonstrated build and evidence is retained.

## 3. Viva preparation

Each member should explain their own contribution and the full project.

**Requirements/design**
- What problem does BMS solve? Who are Admin, Staff and external actors?
- What is in scope/out of scope?
- What is the difference between FR and NFR?
- Why does backend use Controller → Service → Repository → Entity?
- How does Electron wait for backend and database readiness?
- Where is SQLite stored and why outside install directory?

**Quality engineering**
- Explain EP and BVA with a BMS example.
- Difference between unit, integration, system and UAT?
- Difference between defect severity and priority?
- How does RTM prove traceability?
- Difference between pass rate and requirements coverage?
- Why do metrics need denominators and evidence?
- Why is NVD HTTP 524 not proof of a vulnerability or a clean scan?

**Security/release**
- How are passwords stored and Admin-only endpoints protected?
- What are session and CSRF controls for?
- How does sale transaction protect stock and sale data?
- How are backup/restore verified and sessions invalidated?
- Why does printer acceptance require the actual printer?
- What does installer bundle and what user data should survive upgrade/uninstall?

## 4. Evidence checklist

- [ ] Release commit and installer SHA-256 recorded.
- [ ] Backend, frontend and desktop test results retained.
- [ ] Selected manual tests have actual observations/screenshots.
- [ ] Defect lifecycle shows issue → fix PR → retest.
- [ ] Metric calculations show formula, denominator and source.
- [ ] Slides match shipped features.
- [ ] Group members confirm actual contribution summary.
