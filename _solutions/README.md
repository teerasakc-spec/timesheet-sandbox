# 📋 Reference Solutions — AI for Devs Bootcamp

> **For trainers only.** Do NOT include this directory in the attendee sandbox repository.
> Use these files to populate the `answer` branch. See `workshop-guides/00-trainer-operations-guide.md`
> for step-by-step instructions.

## Contents

| Directory | Contents |
|-----------|----------|
| `backend/src/main/java/.../service/` | TimesheetService, BillingService |
| `backend/src/main/java/.../controller/` | TimesheetController (POST, GET, PATCH), BillingMockController (mock billing API) |
| `backend/src/main/java/.../config/` | AppConfig with RestTemplate bean |
| `backend/src/main/java/.../dto/` | ApiResponse, TimesheetRequestDTO, TimesheetResponseDTO, StatusUpdateDTO, BillingRequestDTO |
| `backend/src/main/java/.../exception/` | GlobalExceptionHandler, InvalidStateException, OvertimeLimitException, ResourceNotFoundException |
| `backend/src/main/java/.../repository/` | UserRepository |
| `backend/src/test/java/.../service/` | TimesheetServiceTest (JUnit 5 + Mockito) |
| `frontend/` | Premium dark-mode UI — form, list, stats dashboard, toast notifications |
| `AGENTS.md` | Reference AGENTS.md coding standards file |

> **Note:** `...` = `com/dummyclient/timesheet`. Paths mirror the sandbox Maven project so you can overlay with `cp -r`.

---

## 🔑 Prompts Used to Build These Solutions

Below are the **exact prompts** that generated each solution file. Trainers can use these to demonstrate the power of rich-context prompting, or to regenerate solutions from scratch.

---

### Prompt 1: Backend — `TimesheetService.java` (Task 1)

````
@workspace

Read AGENTS.md first.

**Context:**
- `TimesheetEntry.java` — entity with user (ManyToOne), workDate, hoursWorked, projectCode, description, status (ApprovalStatus Enum, default DRAFT)
- `User.java` — entity with id, email, name
- `TimesheetRepository.java` — extends JpaRepository, has `sumHoursByUserIdAndWorkDate(Long userId, LocalDate date)` returning Double
- `UserRepository.java` — extends JpaRepository<User, Long>
- `TimesheetRequestDTO` — record(Long userId, LocalDate workDate, Double hoursWorked, String projectCode, String description)
- `TimesheetResponseDTO` — record(Long id, String userName, LocalDate workDate, Double hoursWorked, String projectCode, String description, String status)
- `ResourceNotFoundException` — custom exception for 404
- `OvertimeLimitException` — custom exception for 422

**Task — create `saveTimesheet(TimesheetRequestDTO dto)` in `TimesheetService.java`:**
1. Look up User via `UserRepository.findById()` — throw `ResourceNotFoundException` if absent
2. Sum existing hours for that user+date via `timesheetRepository.sumHoursByUserIdAndWorkDate()`
3. If existingHours + dto.hoursWorked() > 8.0, throw `OvertimeLimitException`
4. Map DTO → `TimesheetEntry` entity using `.builder()`, set status = "DRAFT"
5. Save and return `TimesheetResponseDTO`
6. Annotate `@Transactional`. Use `@Slf4j` for logging. Constructor injection only.

Do NOT use `System.out.println`. Do NOT use MapStruct.
````

---

### Prompt 2: Backend — `TimesheetController.java` (Task 2)

````
@workspace

Read AGENTS.md first.

**Context:**
- `TimesheetService.java` — has `saveTimesheet(TimesheetRequestDTO)` returning `TimesheetResponseDTO`
- `ApiResponse<T>` — generic wrapper record with `success`, `data`, `message`. Has `ApiResponse.success(data)` and `ApiResponse.error(msg)`.
- `TimesheetRequestDTO` and `TimesheetResponseDTO` — existing records
- `GlobalExceptionHandler` — already handles ResourceNotFoundException (404) and OvertimeLimitException (422)

**Task — create REST controller `TimesheetController.java`:**
- `@RestController` at `/api/v1/timesheets`
- `@CrossOrigin(origins = "*")` for frontend dev
- `POST /` — accepts `@Valid @RequestBody TimesheetRequestDTO`, returns `ApiResponse<TimesheetResponseDTO>` with HTTP 201
- Use constructor injection. Log the request at INFO level.
````

---

### Prompt 3: Backend — GET + PATCH Status (Tasks 2c, 2d)

````
@workspace

Read AGENTS.md first.

**Context:**
- `TimesheetService.java` — has `saveTimesheet()`
- `TimesheetEntry.java` — entity with `status` field (Enum `ApprovalStatus`: DRAFT, SUBMITTED, APPROVED, REJECTED)
- `TimesheetRepository.java` — extends JpaRepository
- `ResourceNotFoundException` — for 404 errors
- `ApiResponse<T>` — standard response wrapper

**What you must CREATE first:**
1. `InvalidStateException` extending RuntimeException — thrown when a status transition is invalid
2. `StatusUpdateDTO` — record with `@NotNull ApprovalStatus status`
3. Add `InvalidStateException` handler to `GlobalExceptionHandler` → HTTP 409 CONFLICT

**Task — add to `TimesheetService`:**
1. `getAllTimesheets()` — returns `List<TimesheetResponseDTO>` using `findAll()` + stream map
2. `updateStatus(Long timesheetId, String newStatus)` — look up entry, validate transition, update, save
3. Private `validateTransition(currentStatus, newStatus)` with rules:
   - DRAFT → SUBMITTED only
   - SUBMITTED → APPROVED or REJECTED only
   - APPROVED/REJECTED → no changes (throw InvalidStateException)

**Task — add to `TimesheetController`:**
- `GET /api/v1/timesheets` — returns all entries, HTTP 200
- `PATCH /api/v1/timesheets/{id}/status` — accepts `StatusUpdateDTO`, HTTP 200
````

---

### Prompt 4: Frontend — Premium Dark-Mode UI (Wow Moment Demo)

> ⭐ **This is the "Wow Moment" prompt.** Paste it live in front of the audience to demonstrate what AI can generate with rich context.

````
@workspace

Read AGENTS.md first.

**STRICT ENVIRONMENT — DO NOT VIOLATE:**
- Framework: AngularJS 1.7.x ONLY. No TypeScript. No ES6 imports. No build tools.
- Script loading: <script> tags in index.html. NO webpack, NO npm.
- Use angular.module('timesheetApp').component(...)
- Controller style: controllerAs: 'vm'
- DI: array notation ['ServiceName', function(ServiceName) {}]

**Context — read these files:**
- `sandbox/frontend/app.js` — the AngularJS app and `timesheetForm` component
- `sandbox/frontend/timesheet.service.js` — wraps $http for API calls
- `sandbox/frontend/index.html` — the current barebones page
- Backend endpoints: POST /api/v1/timesheets, GET /api/v1/timesheets, PATCH /api/v1/timesheets/{id}/status
- Backend response shape: `{ "success": true, "data": ..., "message": null }`
- Status lifecycle: DRAFT → SUBMITTED → APPROVED / REJECTED
- Seed users: Alice Trainer (id=1), Bob Developer (id=2), Carol Designer (id=3)

**Task — Generate a complete premium dark-mode Timesheet Management UI:**

1. **Page header** — deep indigo/purple gradient with animated star-field dots, badge "AI Bootcamp — Live" with green pulse indicator, title with gradient text highlight
2. **Stats dashboard** — 4 cards (Draft/Pending/Approved/Rejected) counting entries by status, colored top-border accents, animated hover lift, real-time refresh on create/status change
3. **Form card (glassmorphism)** — semi-transparent dark card with backdrop-filter blur, icon title (📝), User <select>, Date + Hours in side-by-side grid row, dark-themed inputs with focus glow, gradient submit button with shimmer sweep animation
4. **List card (glassmorphism)** — icon title (📊), table with separated rows (border-spacing), status badges as pills with emoji + colored glow (⏳ DRAFT gold, 📤 SUBMITTED blue, ✅ APPROVED green, ❌ REJECTED red), gradient action buttons with shadow-on-hover
5. **Toast notifications** — slide-in from top-right corner on status change, auto-dismiss after 3.5s, green for success / red for error
6. **Micro-animations** — card hover translateY with shadow bloom, button press scale, loading pulse bar, fadeSlideIn on messages, star-field parallax in header
7. **Typography** — Google Font 'Inter' wght 400-900, uppercase labels with letter-spacing, tabular-nums on dates/hours
8. **Responsive** — 2-col stats grid on mobile, single-col form row

Create these files:
- `index.html` — full page with all CSS inline in <style>
- `timesheet-list.js` — list component with toast system
- `timesheet-stats.js` — stats dashboard component

The result should look like a premium SaaS dashboard, not a homework assignment.
Do NOT use TypeScript. Do NOT use ES6 imports.
````

---

### Prompt 5: Frontend — `timesheet.service.js` (Task 1)

````
**STRICT ENVIRONMENT — READ BEFORE GENERATING CODE:**
- Framework: AngularJS 1.7.x ONLY. No TypeScript. No ES6 imports.
- Use angular.module('timesheetApp').service(...)
- DI: array notation ['$http', function($http) {}]

**Task — create `TimesheetService` in `timesheet.service.js`:**
- Private constant `API_BASE = '/api/v1/timesheets'`
- `save(entry)` — POST to API_BASE with entry as body, return the $http promise
- `getAll()` — GET API_BASE, return the raw $http promise
- `updateStatus(id, status)` — PATCH to API_BASE/{id}/status with body { status: status }

Do NOT use TypeScript. Do NOT use ES6 imports.
````

---

## 🌇 Afternoon Session — Billing Integration

These prompts build the **"correct" solution** for Issue #89 (Billing API Sync).
The afternoon session is designed for trainees to attempt this themselves first, then compare against these reference solutions during the autopsy.

---

### Prompt 6: Backend — `BillingService.java` (Issue #89 — Correct Version)

````
@workspace

Read AGENTS.md first.

**Context:**
- `TimesheetEntry.java` — entity with user (ManyToOne), workDate, hoursWorked, projectCode, status, description
- `User.java` — entity with email, employeeId
- `BillingRequestDTO` — record(String employeeId, String projectCode, LocalDate workDate, Double hoursWorked)
- `AppConfig.java` — provides a `RestTemplate` bean
- `application.properties` has `billing.api.url` and `billing.api.key`

**Task — create `BillingService.java`:**
1. `@Service` with constructor injection of `RestTemplate`
2. Inject `billing.api.url` and `billing.api.key` via `@Value` — NEVER hardcode credentials
3. Method `syncApprovedTimesheet(TimesheetEntry entry)`:
   - Build `HttpHeaders` with `X-API-Key` header and `Content-Type: application/json`
   - Map entity → `BillingRequestDTO` (use `entry.getUser().getEmail()` as employeeId)
   - POST via `restTemplate.postForEntity()`
   - Log success with timesheetId and HTTP status
   - Catch exceptions: log error but do NOT re-throw (approval must not be rolled back)
4. Use `@Slf4j` for logging. Do NOT use `System.out.println`.
````

---

### Prompt 7: Backend — `BillingMockController.java` (Mock Service Provider)

````
@workspace

Read AGENTS.md first.

**Context:**
- `BillingService.java` POSTs to an external billing API
- For the workshop, we need a mock endpoint inside the same app

**Task — create `BillingMockController.java`:**
1. `@RestController` at `/mock/billing/v1`
2. `POST /entries` endpoint:
   - Accept `@RequestHeader("X-API-Key")` (optional) and `@RequestBody Map<String, Object>`
   - If API key is missing/blank → return 401 with error message
   - Otherwise → log the received payload, generate a receipt ID ("BILL-" + random UUID prefix), return 200 with success + receiptId + processedAt
3. Log with emoji prefix `📥 [Mock Billing]` so it stands out in server logs

Update `application.properties`:
- `billing.api.url` default → `http://localhost:8080/mock/billing/v1/entries`
- `billing.api.key` default → `sk-dev-mock-key-for-workshop`
````

---

### Prompt 8: Backend — Wire Billing into Approval Flow

````
@workspace

Read AGENTS.md first.

**Context:**
- `TimesheetService.java` — has `updateStatus(Long id, String newStatus)` with state machine validation
- `BillingService.java` — has `syncApprovedTimesheet(TimesheetEntry entry)`
- Status lifecycle: DRAFT → SUBMITTED → APPROVED / REJECTED

**Task — wire billing sync into the approval flow:**
1. Inject `BillingService` into `TimesheetService` (constructor injection via `@RequiredArgsConstructor`)
2. In `updateStatus()`, after saving the status change:
   - If newStatus is "APPROVED", call `billingService.syncApprovedTimesheet(saved)`
   - This must be non-blocking — BillingService already catches its own exceptions
3. Do NOT change any other logic.
````
