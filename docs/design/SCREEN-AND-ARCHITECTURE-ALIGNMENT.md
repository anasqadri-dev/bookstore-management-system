# Delivered screen and architecture alignment

**Baseline:** source in the release branch at the time this supplement was created.  
**Canonical references:** submitted SRS §1.4, §2, §4.2; submitted SDS §1–§4.  
**Editable diagrams:** [Implemented System Architecture](IMPLEMENTED-SYSTEM-ARCHITECTURE.mmd).

This supplement updates the SDS-to-code mapping without changing the approved SRS requirements.

## 1. Delivered navigation and role matrix

The React shell in `frontend/src/app/page.tsx` declares nine navigation entries. `frontend/src/lib/permissions.mjs` is the client visibility policy; Spring Security's method-level authorization remains the actual API security boundary.

| Delivered navigation entry | Component | Admin | Staff | SRS/design mapping |
|---|---|---:|---:|---|
| Dashboard | `DashboardOverview.tsx` | Yes | Yes | Dashboard prototype in SDS |
| Books Inventory | `BooksInventory.tsx` | Manage | Read/search | SDS Books Inventory; FR-04–FR-09 |
| Sales / POS | `SalesPOS.tsx` | Yes | Yes | SDS Sales/POS; FR-10–FR-14 |
| Suppliers | `Suppliers.tsx` | Yes | No | SDS Suppliers; FR-19 |
| Sales History | `SalesHistory.tsx` | Yes | Yes | Read-only saved receipts and reprint support; relates to FR-14/FR-27, but the separate screen is not explicitly named in SRS |
| Purchase Orders | `PurchaseOrders.tsx` | Yes | No | Purchasing/goods-received function included in SDS Suppliers; FR-20–FR-21 |
| School Orders | `SchoolOrders.tsx` | Yes | No | SDS School Orders; FR-15–FR-18 |
| Reports | `Reports.tsx` | Yes | No | SDS Reports; FR-22, FR-23, FR-27 |
| Settings | `Settings.tsx` | Yes | No | SDS Settings; FR-24–FR-26 |

The seven screen groups in the submitted SDS remain the functional grouping. The separate **Purchase Orders** item is a navigation decomposition of the SDS Suppliers/purchasing group, not a new business function. **Sales History** is a separate delivered view that makes persisted receipt retrieval/reprinting accessible; the source SRS includes receipt and printing requirements (FR-14/FR-27), but does not name a dedicated Sales History screen. It must therefore be documented as an implementation refinement and approved by the instructor/team as a change record if required by course process. It must not be represented as an original named SRS screen.

## 2. Actual authorization boundary

| Permission | Admin | Staff | Evidence location |
|---|---:|---:|---|
| Dashboard, product search/view and stock visibility | Yes | Yes | `permissions.mjs`, ProductController GET methods |
| Product create/update/delete | Yes | No | ProductController `@PreAuthorize("hasRole('ADMIN')")` |
| POS, saved receipts and Sales History view | Yes | Yes | Sales routes/controllers and frontend permission policy |
| Suppliers, school administration, purchase orders | Yes | No | Controller-level `@PreAuthorize("hasRole('ADMIN')")` |
| Reports, user administration, backup/restore | Yes | No | Admin-only API controllers and Settings route |

The SRS's Staff use-case associations are UC-01, UC-02, UC-06, UC-07 and UC-08. Admin is associated with UC-01 through UC-18. The client-side menu only improves usability; direct API requests remain protected by backend authorization.

## 3. Implemented runtime architecture

Use [IMPLEMENTED-SYSTEM-ARCHITECTURE.mmd](IMPLEMENTED-SYSTEM-ARCHITECTURE.mmd) as the editable component/deployment diagram source.

The delivered Electron main process:

1. Acquires a single-instance lock.
2. Starts the Spring Boot backend first and polls `/api/health` until backend and database readiness are reported.
3. Starts the Next.js standalone frontend server bound to `127.0.0.1:3000`.
4. Creates the BrowserWindow only after both local services are ready.
5. Stores the SQLite file under Electron's per-user `app.getPath("userData")` directory.
6. Exposes only the narrow backup-file picker and receipt-print methods through the isolated preload bridge.
7. Stops the child processes during application exit.

The backend binds to loopback `127.0.0.1:8080`. The renderer's shared API client calls the local REST API. No hosted API or cloud database is part of the packaged core workflow.

### Backend architecture style

The backend retains the four layers required by the SDS:

1. **Controller/API:** HTTP routing, request validation and response mapping.
2. **Service:** business rules, calculations, transactional orchestration.
3. **Repository:** database queries and persistence.
4. **Entity/model:** persisted domain state.

SQLite is the local persistence engine. Keep this as one layered architecture; do not describe the backend as MVC in a second competing architecture style.

## 4. Design-to-source walkthrough

| SDS design element | Current source location | Current status |
|---|---|---|
| Desktop shell | `desktop/main.cjs` | Implemented |
| Preload/security boundary | `desktop/preload.cjs` | Implemented |
| Frontend shell/navigation | `frontend/src/app/page.tsx` | Implemented |
| Client-side role visibility | `frontend/src/lib/permissions.mjs` | Implemented; not the security boundary |
| Shared REST client | `frontend/src/lib/api.ts` and `api-core.mjs` | Implemented |
| Backend REST controllers | `backend-bookstore-management-system/src/main/java/.../controller` | Implemented |
| Backend service/repository/entity layers | Corresponding feature package directories | Implemented |
| Local SQLite persistence | Backend application configuration and desktop runtime | Implemented |
| Backup/restore file dialogs | Desktop IPC plus Settings component | Implemented; clean-Windows restore acceptance remains |
| Receipt print | POS/Sales History print views plus Electron IPC | Implemented; physical printer acceptance remains |
| UI prototypes/screenshots | Existing submitted SDS prototypes and UI | Must be refreshed after final visual review |

## 5. Required canonical SDS update

The editable source diagram and mapping above are now in the repository. Before claiming Deliverable 3 is fully revised:

- [ ] Update SDS §1 component/deployment diagram with the delivered Electron process lifecycle and local loopback services.
- [ ] Update SDS §1.2 technology/component table to say Electron and the standalone frontend are implemented.
- [ ] Keep the four-layer backend model and SQLite local storage explicit.
- [ ] Update SDS §3.1 screen list: show Purchase Orders as a separate navigation view within the Suppliers/purchasing functional group.
- [ ] Add Sales History as a delivered receipt-retrieval/reprint view and record its FR-14/FR-27 design refinement/change approval.
- [ ] Update SDS §3.2 prototypes to match the current UI, including light/dark appearance where applicable.
- [ ] Update SDS §4.2 repository structure to match the current source tree.
- [ ] Have a second contributor verify all nine navigation entries and permissions against source.
- [ ] Render the editable Mermaid architecture source and replace the corresponding diagram in the canonical SDS PDF.
- [ ] Re-export and review the canonical SDS PDF.

## 6. Acceptance limits

Automated source review and CI can establish the architecture files and build pipeline, but cannot establish real Windows printer output, physical offline operation, user usability or display scaling on the shop PC. These remain in the relevant Windows/performance/usability acceptance checklists and must not be marked passed without recorded results.
