package com.dummyclient.timesheet.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Timesheet operations.
 * Base path: /api/v1/timesheets
 *
 * ════════════════════════════════════════════════════════════
 *  🛠 WORKSHOP TASK — Part 3, Morning Session (09:45–10:45)
 * ════════════════════════════════════════════════════════════
 *
 * This class body is intentionally empty.
 * Use your AI assistant to implement:
 *
 *   Task 1 (Issue #19):
 *     POST /api/v1/timesheets
 *     — Accepts a TimesheetRequestDTO in the request body (@Valid @RequestBody)
 *     — Calls timesheetService.saveTimesheet(dto)
 *     — Returns ResponseEntity<TimesheetResponseDTO> with HTTP 201 CREATED
 *
 *   Task 2 (Issue #19 extension):
 *     POST /api/v1/timesheets/{id}/submit
 *     — Changes status from DRAFT to SUBMITTED
 *     — Returns HTTP 409 CONFLICT if already SUBMITTED or APPROVED
 *
 * RICH-CONTEXT PROMPT TIP:
 *   Tell the AI the existing patterns in the project:
 *   ResponseEntity, @Valid, @RestController, @RequestMapping.
 *   Reference TimesheetService and the DTO class names you created.
 */
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/timesheets")
@RequiredArgsConstructor
public class TimesheetController {

    // ← Attendees will inject TimesheetService and implement endpoints here

}
