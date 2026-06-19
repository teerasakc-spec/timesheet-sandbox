# 📋 GitHub Issues — Pre-Create Before the Workshop

> **Trainer Instructions:**
> Create both issues below in the sandbox repository **before** attendees arrive.
> Copy each block verbatim into GitHub's "New Issue" form.
> Label, assign, and pin them as described.

---

## Issue #19 — Backend Task

**Title:**
```
Implement Timesheet Submission Endpoint
```

**Labels:** `backend`, `enhancement`
**Assignee:** *(Leave unassigned — attendees self-assign during workshop)*
**Milestone:** Morning Session

**Body:**
```markdown
## 📋 Summary
Create a REST endpoint that allows an employee to submit a timesheet entry.
This is the primary backend task for Part 3 of the morning session.

## ✅ Acceptance Criteria
- [ ] `POST /api/v1/timesheets` accepts a JSON body and returns HTTP `201 Created`
- [ ] Request body fields: `userId` (Long), `workDate` (String: yyyy-MM-dd),
      `hoursWorked` (Double), `projectCode` (String), `description` (String)
- [ ] Response body includes the saved entry: `id`, `userName`, `workDate`, `hoursWorked`,
      `projectCode`, `description`, `status` (always `"DRAFT"` on creation)
- [ ] Returns HTTP `404` with an error message if `userId` does not exist
- [ ] Returns HTTP `422` with an error message if total hours on `workDate`
      would exceed 8.0 hours (`OvertimeLimitException`)
- [ ] Endpoint is accessible from the AngularJS frontend (CORS must be configured)

## 🔧 Technical Notes
- Controller class: `TimesheetController.java` (skeleton already provided)
- Service class: `TimesheetService.java` (skeleton already provided)
- You will need to CREATE: `TimesheetRequestDTO.java`, `TimesheetResponseDTO.java`
- You will need to CREATE: `OvertimeLimitException.java`,
  `ResourceNotFoundException.java`
- Use `@Valid` and `@RequestBody` on the controller method
- Use `@ControllerAdvice` or `@ExceptionHandler` for error responses
- For `hoursWorked` validation (0.5 to 8.0), use `@DecimalMin` and `@DecimalMax` (standard `@Min` does not support decimals)

## 🤖 AI Prompt Strategy
Use the Rich-Context prompting technique from Part 2:
- Reference the existing entity files by name in your @workspace prompt
- Specify the exact exception names and HTTP status codes expected
- Ask for DTOs, the service method, AND the controller endpoint in one prompt

## 📎 Related Issues
- #20 (Frontend — Submit button validation, connects to this endpoint)
```

---

## Issue #20 — Frontend Task

**Title:**
```
Bug: Submit button remains enabled when hoursWorked is invalid
```

**Labels:** `frontend`, `bug`
**Assignee:** *(Leave unassigned — attendees self-assign during workshop)*
**Milestone:** Morning Session

**Body:**
```markdown
## 📋 Summary
The "Submit Timesheet" button on the timesheet form does not disable itself
when the user enters invalid values for `hoursWorked` (e.g., negative numbers,
zero, or values greater than 8). It also fires when `workDate` and
`projectCode` are empty, causing a failed API call with no user feedback.

## 🐛 Steps to Reproduce
1. Open `index.html` in a browser.
2. Leave all fields blank.
3. Click "Submit Timesheet".
4. **Expected:** Button is disabled / error shown.
5. **Actual:** `submitTimesheet()` fires, `console.log` runs with null values.

## ✅ Acceptance Criteria
- [ ] Submit button is **DISABLED** when `hoursWorked` is empty, ≤ 0, or > 8
- [ ] Submit button is **DISABLED** when `workDate` is empty
- [ ] Submit button is **DISABLED** when `projectCode` is empty
- [ ] Button shows a tooltip: `"Please fill in all required fields correctly"`
      when in the disabled state
- [ ] Button re-enables **immediately** when all fields are valid
- [ ] The `hoursWorked` input has `min="0.5"`, `max="8"`, and `required`
      attributes added

## 🔧 Technical Notes
- File: `frontend/index.html`
- Framework: **AngularJS 1.7** (NOT Angular 2+)
- No TypeScript. No ES6 modules. Use standard AngularJS directives only.
- Use `ng-disabled` with a compound boolean expression
- Use `ng-class` to apply `.btn--disabled` CSS class when disabled
- Wrap the form with `name="timesheetForm"` for AngularJS form state access
- Add a `title` attribute binding for the tooltip text

## 🤖 AI Prompt Strategy
This is the **trap exercise** from the afternoon session — be specific about versions:
- State: "AngularJS 1.7, NOT Angular 2+"
- State: "No TypeScript, no @Component, no ES6 imports"
- State: "Use ng-disabled, ng-class with the existing $scope controller"

## 📎 Related Issues
- #19 (Backend — This frontend form will call the endpoint from Issue #19)
```

---

> **Trainer Checklist Before Opening Day:**
> - [ ] Issue #19 created and visible in the repo
> - [ ] Issue #20 created and visible in the repo
> - [ ] Both issues are **open** (not closed)
> - [ ] Sandbox repo is accessible to all attendees (clone URL shared)
> - [ ] Attendees have Java 17+ and Maven installed (`mvn -v` works)
> - [ ] H2 console URL shared: `http://localhost:8080/h2-console`
>       JDBC URL: `jdbc:h2:mem:timesheetdb`
