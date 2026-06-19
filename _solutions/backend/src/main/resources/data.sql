-- =============================================================
-- Seed Data — Timesheet Sandbox (_solutions)
-- Loaded automatically by Spring Boot on startup (H2 in-memory)
-- =============================================================

-- Seed users (with employeeId and role)
INSERT INTO users (id, email, name, employee_id, role) VALUES (1, 'alice@example.com', 'Alice Trainer',   'EMP-001', 'MANAGER');
INSERT INTO users (id, email, name, employee_id, role) VALUES (2, 'bob@example.com',   'Bob Developer',   'EMP-002', 'EMPLOYEE');
INSERT INTO users (id, email, name, employee_id, role) VALUES (3, 'carol@example.com', 'Carol Designer',  'EMP-003', 'EMPLOYEE');

-- Seed timesheet entries (with description and submittedAt where applicable)
INSERT INTO timesheet_entries (user_id, work_date, hours_worked, project_code, description, status, submitted_at)
  VALUES (1, CURRENT_DATE - 2, 7.5, 'PROJ-001', 'Sprint planning and backlog grooming', 'SUBMITTED', CURRENT_TIMESTAMP);

INSERT INTO timesheet_entries (user_id, work_date, hours_worked, project_code, description, status, submitted_at)
  VALUES (2, CURRENT_DATE - 1, 4.0, 'PROJ-002', 'API endpoint implementation', 'DRAFT', NULL);

INSERT INTO timesheet_entries (user_id, work_date, hours_worked, project_code, description, status, submitted_at)
  VALUES (3, CURRENT_DATE,     8.0, 'PROJ-001', 'UI wireframes and design review', 'DRAFT', NULL);
