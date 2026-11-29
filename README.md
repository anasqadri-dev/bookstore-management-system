# Bookstore Management System (BMS)

A simple, local-first desktop application for managing the daily work of **Qadri Book Store, Shahi Bazaar, Rohri, Pakistan**.

The Bookstore Management System brings inventory, cash sales, school orders, suppliers, purchase orders, reports and account management together in one application. It is developed as a Software Quality Engineering project for **CS304 at Sukkur IBA University, Fall 2026**.

**GitHub repository:** https://github.com/anasqadri-dev/bookstore-management-system  
**Windows desktop release:** [Download Bookstore Management System v0.1.0](https://github.com/anasqadri-dev/bookstore-management-system/releases/tag/v0.1.0)

---

## 1. Main features

| Module | What you can do |
|---|---|
| Dashboard | View a summary of bookstore activity and important information. |
| Inventory | Add, view, search, update and manage books, prices and stock quantities. |
| Point of Sale (POS) | Prepare a cash sale, add books to the cart, calculate the total and save the sale. |
| Sales History | Find previous sales and open their saved receipts. |
| Receipt Printing | Print saved receipts using 58 mm, 80 mm or A4/PDF layouts. |
| School Management | Save school information and use it when preparing school orders. |
| School Orders | Create school orders, prepare quotations and manage order progress. |
| Suppliers | Save and manage supplier information. |
| Purchase Orders | Create purchase orders and record received stock. |
| Reports | View sales and inventory reports. |
| User Management | Allow the Admin to manage Staff accounts and access. |
| Backup and Restore | Create a database backup and restore data through Settings. |

## 2. User roles

The application has two login roles:

| Role | Main responsibilities |
|---|---|
| **Admin** | Manages the bookstore system, inventory, users, schools, suppliers, purchases, reports, backups and other administrative functions. |
| **Staff** | Uses the permitted counter functions, including product search, stock viewing, cash sales and receipts. |

School, Supplier and Walk-in Customer are external business participants. They do not need BMS login accounts.

## 3. Technology stack

| Part | Technology |
|---|---|
| Backend | Java 25, Spring Boot 4.1.2, Spring Security |
| Backend data access | Spring Data JPA and Hibernate |
| Database | SQLite |
| Frontend | Next.js 16, React 19, TypeScript |
| Styling | Tailwind CSS 4 |
| Desktop application | Electron |
| JavaScript runtime and package manager | Node.js 22 and npm |
| Backend testing | JUnit 5, Spring Boot Test and Mockito |
| Frontend testing | Node.js built-in test runner, Vitest and React Testing Library |
| Desktop testing | Node.js built-in test runner |
| Version control | Git and GitHub |
| Build and quality checks | Maven Wrapper and GitHub Actions |

## 4. How the application works

The desktop application uses three main parts:

1. **Electron** opens and manages the Windows desktop application.
2. **Next.js frontend** displays the screens and communicates with the backend.
3. **Spring Boot backend** checks requests, applies business rules and saves information in SQLite.

The backend follows four layers:

`Controller → Service → Repository → Entity`

- **Controller:** receives requests from the frontend.
- **Service:** applies the bookstore's rules and calculations.
- **Repository:** communicates with the database.
- **Entity:** represents information stored in database tables.

The application runs its services locally. The backend uses the loopback address `127.0.0.1` and the default API port is `8080`. The frontend development server uses port `3000`.

The SQLite database is stored in the Windows user's application-data folder by default:

`%APPDATA%\BookstoreManagementSystem\bookstore.db`

The database location can be changed with the `BMS_DATABASE_PATH` environment variable.

## 5. Repository structure

The main folders are organised as follows:

```text
bookstore-management-system/
│
├── backend-bookstore-management-system/
│   ├── src/main/java/       # Spring Boot application code
│   ├── src/main/resources/  # Configuration and database schema
│   ├── src/test/java/       # Backend automated tests
│   ├── docs/                # Backend guides and technical documents
│   └── mvnw.cmd             # Maven Wrapper for Windows
│
├── frontend/
│   ├── src/app/             # Next.js application
│   ├── src/components/      # Dashboard and feature screens
│   ├── src/lib/             # API and shared frontend functions
│   └── tests/               # Frontend automated tests
│
├── desktop/
│   ├── main.cjs             # Electron main process
│   ├── preload.cjs          # Safe functions exposed to the UI
│   ├── runtime-core.cjs     # Desktop runtime management
│   └── tests/               # Desktop runtime tests
│
├── docs/
│   ├── requirements/        # SRS and requirement documents
│   ├── design/              # Software design documents
│   ├── sqa/                 # Quality assurance documents
│   └── testing/             # Test plans, results and metrics
│
├── .github/
│   ├── ISSUE_TEMPLATE/      # Issue templates
│   ├── workflows/           # Automated build and test workflows
│   └── PULL_REQUEST_TEMPLATE.md
│
├── security/                # Security test fixtures
├── CONTRIBUTING.md
├── LICENSE
└── README.md
```

## 6. Download and install the Windows application

The Windows installer is available from the project's GitHub Releases page.

1. Open the [Bookstore Management System v0.1.0 release](https://github.com/anasqadri-dev/bookstore-management-system/releases/tag/v0.1.0).
2. Download `Bookstore.Management.System.Setup.0.1.0.exe`.
3. Run the installer and choose the installation folder.
4. Open Bookstore Management System from the desktop shortcut or Start Menu.
5. On a new database, the application displays the one-time **Create your Admin account** screen.
6. Enter the Admin's full name, username and a unique password.
7. After creating the account, sign in using those details.

There is no shared default Admin password. The first Admin chooses the password during setup.

## 7. Run the project locally (Windows)

Use these instructions when you want to run the project from its source code instead of opening the installed desktop application.

### Prerequisites

Install the following tools:

- **JDK 25** — required to run and build the Java backend.
- **Node.js 22** — includes npm and is used by the frontend and Electron tooling.
- **Git** — required to download the repository.

You do not need to install Maven separately because the backend includes the Maven Wrapper. An internet connection is normally needed the first time to download project dependencies.

### Step 1 — Download the project

Open PowerShell and run:

```powershell
git clone https://github.com/anasqadri-dev/bookstore-management-system.git
cd bookstore-management-system
```

### Step 2 — Start the backend

Open the first PowerShell terminal:

```powershell
cd backend-bookstore-management-system
.\mvnw.cmd spring-boot:run
```

The backend starts at:

`http://127.0.0.1:8080`

Keep this terminal open while using the application.

### Step 3 — Start the frontend

Open a second PowerShell terminal from the project root:

```powershell
cd frontend
npm ci
npm run dev
```

Open your browser and visit:

`http://127.0.0.1:3000`

The frontend connects to the local backend automatically.

### Step 4 — Create the first Admin account

When the database is new, the application displays the first-time Admin setup form.

Enter:
- Owner/Admin full name.
- Admin username.
- A unique password.
- Password confirmation.

The first Admin account is created only once for that database. After setup, use the normal login screen.

For more information, see [Backend README — Initial Admin Account Provisioning](backend-bookstore-management-system/README.md#initial-admin-account-provisioning).

## 8. Run the desktop application from source

To run the Electron desktop shell during development, first prepare the backend JAR and frontend standalone build.

From the repository root, run the following commands in order:

**Build the backend:**

```powershell
cd backend-bookstore-management-system
.\mvnw.cmd clean package -DskipTests
```

**Build the frontend for Electron:**

```powershell
cd ..\frontend
npm ci
npm run build:desktop
```

**Start the Electron application:**

```powershell
cd ..\desktop
npm install
npm test
npm start
```

The desktop development runtime uses JDK 25 from `JAVA_HOME` or the system PATH and the backend JAR created in the backend folder.

For desktop packaging details, see [desktop/README.md](desktop/README.md). The Windows installer workflow is defined in `.github/workflows/desktop-windows.yml`.

## 9. Run tests and quality checks

The project includes automated tests for backend logic, frontend behavior, API communication, accessibility rules, permissions, database operations and the Electron runtime.

### Backend tests

Run from `backend-bookstore-management-system/`:

```powershell
.\mvnw.cmd clean test
```

### Frontend tests and checks

Run from `frontend/`:

```powershell
npm ci
npm test
npm run test:ui
npm run lint
npm run build
```

### Electron tests

Run from `desktop/`:

```powershell
npm install
npm test
```

### Recorded quality results

The local test session on 29 November 2026 recorded:

| Test group | Passed | Failed | Total |
|---|---:|---:|---:|
| Java backend tests | 239 | 0 | 239 |
| Frontend and Electron Node.js tests | 62 | 0 | 62 |
| **Total local tests** | **301** | **0** | **301** |

The VS Code Test Coverage view displayed **84.37% overall BMS code coverage**.

GitHub Actions also recorded **306 automated tests passed and 0 failed** across the backend, frontend and Electron test groups. These are separate test executions.

For calculations and detailed results, see the [Software Quality Metrics Report](docs/testing/QUALITY-METRICS-REPORT.md) and [Test Execution and Defect Report](docs/testing/TEST-EXECUTION-AND-DEFECT-REPORT.md).

## 10. GitHub Actions

The repository uses GitHub Actions to run project checks automatically.

| Workflow | Purpose |
|---|---|
| `.github/workflows/backend-ci.yml` | Builds the backend and runs Java tests. |
| `.github/workflows/frontend-ci.yml` | Installs frontend dependencies, runs tests, lint and production build. |
| `.github/workflows/desktop-windows.yml` | Builds and tests the Windows desktop application and installer. |
| `.github/workflows/dependency-security.yml` | Checks project dependencies for known security vulnerabilities. |

You can see workflow runs in the repository's [Actions tab](https://github.com/anasqadri-dev/bookstore-management-system/actions).

## 11. Project documentation

The `docs/` folder contains the documentation prepared for the Software Quality Engineering course.

| Document | File |
|---|---|
| Project Proposal | [docs/Project Proposal.pdf](docs/Project%20Proposal.pdf) |
| Instructor's Project Requirements | [docs/SQE Project Requirements Description.pdf](docs/SQE%20Project%20Requirements%20Description.pdf) |
| Software Requirements Specification | [SRS PDF](docs/requirements/Bookstore-Management-System-SRS.pdf) |
| Functional Requirements Register | [FUNCTIONAL-REQUIREMENTS-REGISTER.md](docs/requirements/FUNCTIONAL-REQUIREMENTS-REGISTER.md) |
| Use-Case Actor Traceability | [USE-CASE-ACTOR-TRACEABILITY.md](docs/requirements/USE-CASE-ACTOR-TRACEABILITY.md) |
| Software Design Specification | [SDS PDF](docs/design/Bookstore-Management-System-SDS.pdf) |
| Software Quality Assurance Plan | [SOFTWARE-QUALITY-ASSURANCE-PLAN.md](docs/sqa/SOFTWARE-QUALITY-ASSURANCE-PLAN.md) |
| Code Review Checklist | [CODE-REVIEW-CHECKLIST.md](docs/sqa/CODE-REVIEW-CHECKLIST.md) |
| Test Plan | [TEST-PLAN.md](docs/testing/TEST-PLAN.md) |
| Test Cases | [TEST-CASES.md](docs/testing/TEST-CASES.md) |
| BVA and Equivalence Partitioning | [BVA-EP-ANALYSIS.md](docs/testing/BVA-EP-ANALYSIS.md) |
| Requirements Traceability Matrix | [REQUIREMENTS-TRACEABILITY-MATRIX.md](docs/testing/REQUIREMENTS-TRACEABILITY-MATRIX.md) |
| Test Execution and Defect Report | [TEST-EXECUTION-AND-DEFECT-REPORT.md](docs/testing/TEST-EXECUTION-AND-DEFECT-REPORT.md) |
| Defect Triage Log | [DEFECT-TRIAGE-LOG.md](docs/testing/DEFECT-TRIAGE-LOG.md) |
| Software Quality Metrics Report | [QUALITY-METRICS-REPORT.md](docs/testing/QUALITY-METRICS-REPORT.md) |
| GitHub Workflow | [GITHUB-WORKFLOW.md](docs/GITHUB-WORKFLOW.md) |

More technical instructions are available in:
- [Backend README](backend-bookstore-management-system/README.md)
- [Frontend README](frontend/README.md)
- [Desktop README](desktop/README.md)
- [Backend API Contract](backend-bookstore-management-system/docs/API-CONTRACT.md)
- [Database Backup and Restore Guide](backend-bookstore-management-system/docs/DATABASE-BACKUP-RESTORE.md)
- [Windows Acceptance Checklist](desktop/WINDOWS-ACCEPTANCE-CHECKLIST.md)

## 12. Team

Software Engineering, Sukkur IBA University — Fall 2026.

| Team member | Responsibility |
|---|---|
| Muhammad Anas Qadri | Project coordination, architecture and integration |
| Isra Memon | UI/UX and feature development |
| Muhammad Waleed | Quality assurance and testing |

**Instructor:** Dr. Khursheed Ali

## 13. Contributing

The project uses GitHub for version control and team collaboration.

For new work:

1. Create a branch from `develop`.
2. Use a clear branch name such as `feature/inventory-search`, `bugfix/receipt-total`, `test/sales-validation` or `docs/readme-update`.
3. Make small commits with clear messages.
4. Run the relevant tests.
5. Open a Pull Request targeting `develop`.
6. Request a review from another team member.
7. Address feedback and merge after approval.

Read [CONTRIBUTING.md](CONTRIBUTING.md) for the full guidelines.

## 14. License

This project is licensed under the [MIT License](LICENSE).

---

**Bookstore Management System**  
Developed for Software Quality Engineering (CS304)  
Sukkur IBA University — Fall 2026
