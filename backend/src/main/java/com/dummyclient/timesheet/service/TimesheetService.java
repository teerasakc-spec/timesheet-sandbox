package com.dummyclient.timesheet.service;

import com.dummyclient.timesheet.repository.TimesheetRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service layer for Timesheet business logic.
 *
 * ════════════════════════════════════════════════════════════
 *  🛠 WORKSHOP TASK — Part 3, Morning Session (09:45–10:45)
 * ════════════════════════════════════════════════════════════
 *
 * This class body is intentionally empty.
 * Use your AI assistant to implement the following method:
 *
 *   public TimesheetResponseDTO saveTimesheet(TimesheetRequestDTO dto)
 *
 * Your implementation MUST:
 *   1. Validate that the user exists (UserRepository.findById), throw
 *      ResourceNotFoundException if not found.
 *   2. Sum hours already logged on dto.workDate() via TimesheetRepository.
 *   3. If existingHours + dto.hoursWorked() > 8.0, throw OvertimeLimitException.
 *   4. Map the DTO to TimesheetEntry, set status = ApprovalStatus.DRAFT, save and return a
 *      TimesheetResponseDTO.
 *
 * RICH-CONTEXT PROMPT TIP:
 *   Tell the AI: the project, the entity names, the DTOs expected,
 *   the exceptions to throw, and the repository methods available.
 *   Reference actual file names in your @workspace prompt.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TimesheetService {

    private final TimesheetRepository timesheetRepository;

    // ← Attendees will implement saveTimesheet() here using AI

}
