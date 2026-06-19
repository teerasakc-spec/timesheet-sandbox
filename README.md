# 🛠️ Timesheet Sandbox — AI for Devs Bootcamp

> Clone this repo. Run the app. Use AI to build the rest.

---

## ⚡ Quick Start

### Backend (Spring Boot)

```bash
cd sandbox/backend
mvn spring-boot:run
```

- API base URL: `http://localhost:8080/api/v1/timesheets`
- H2 Console: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:timesheetdb`
  - Username: `sa` | Password: *(leave blank)*

### Frontend (AngularJS)

Open `sandbox/frontend/index.html` directly in your browser.
No build step, no npm — just open the file.

---

## 📁 Project Structure

```
sandbox/
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/dummyclient/timesheet/
│       │   ├── TimesheetApplication.java       ← Entry point (complete)
│       │   ├── entity/
│       │   │   ├── User.java                   ← Complete
│       │   │   └── TimesheetEntry.java         ← Complete
│       │   ├── repository/
│       │   │   └── TimesheetRepository.java    ← EMPTY — add query methods
│       │   ├── service/
│       │   │   └── TimesheetService.java       ← EMPTY — implement saveTimesheet()
│       │   └── controller/
│       │       └── TimesheetController.java    ← EMPTY — implement POST endpoint
│       └── resources/
│           ├── application.properties          ← Complete
│           └── data.sql                        ← Seed data (3 users, 3 entries)
└── frontend/
    ├── index.html                              ← FLAWED — fix ng-disabled (Issue #20)
    └── app.js                                  ← LEGACY — refactor to component

issues-to-create.md                             ← Pre-create these in GitHub
```

---

## 🎯 Your Tasks

| # | Issue | File to Edit | What to Build |
|---|-------|-------------|---------------|
| 1 | [#19](../../issues/19) | `TimesheetService.java` + `TimesheetController.java` | POST endpoint with overtime validation |
| 2 | [#20](../../issues/20) | `index.html` + `app.js` | Fix submit button + refactor to component |

---

## ✅ Prerequisites

| Tool | Min Version | Check |
|------|-------------|-------|
| Java | 17+ | `java -version` |
| Maven | 3.8+ | `mvn -v` |
| Browser | Chrome / Firefox | — |
| AI Tool | Copilot / Cursor / Gemini | — |

---

*AI for Devs Bootcamp — Sandbox Repository*
