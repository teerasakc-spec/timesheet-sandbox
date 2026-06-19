package com.dummyclient.timesheet.service;

import com.dummyclient.timesheet.dto.TimesheetRequestDTO;
import com.dummyclient.timesheet.dto.TimesheetResponseDTO;
import com.dummyclient.timesheet.entity.ApprovalStatus;
import com.dummyclient.timesheet.entity.TimesheetEntry;
import com.dummyclient.timesheet.entity.User;
import com.dummyclient.timesheet.exception.InvalidStateException;
import com.dummyclient.timesheet.exception.OvertimeLimitException;
import com.dummyclient.timesheet.exception.ResourceNotFoundException;
import com.dummyclient.timesheet.repository.TimesheetRepository;
import com.dummyclient.timesheet.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Service layer for Timesheet business logic.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TimesheetService {

    private static final double DAILY_HOUR_LIMIT = 8.0;

    private final TimesheetRepository timesheetRepository;
    private final UserRepository userRepository;
    private final BillingService billingService;

    @Transactional
    public TimesheetResponseDTO saveTimesheet(TimesheetRequestDTO dto) {
        log.info("Saving timesheet for userId={} on date={}", dto.userId(), dto.workDate());

        User user = userRepository.findById(dto.userId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "User not found: " + dto.userId()
            ));

        Double existingHours = timesheetRepository
            .sumHoursByUserIdAndWorkDate(dto.userId(), dto.workDate());

        if (existingHours + dto.hoursWorked() > DAILY_HOUR_LIMIT) {
            throw new OvertimeLimitException(
                "Daily limit exceeded. Already logged: " + existingHours + "h"
            );
        }

        TimesheetEntry entry = TimesheetEntry.builder()
            .user(user)
            .workDate(dto.workDate())
            .hoursWorked(dto.hoursWorked())
            .projectCode(dto.projectCode())
            .description(dto.description())
            .build();

        TimesheetEntry saved = timesheetRepository.save(entry);
        log.info("Timesheet saved id={}", saved.getId());

        return toResponseDTO(saved);
    }

    public List<TimesheetResponseDTO> getAllTimesheets() {
        log.info("Fetching all timesheets");
        return timesheetRepository.findAll().stream()
            .map(this::toResponseDTO)
            .toList();
    }

    @Transactional
    public TimesheetResponseDTO updateStatus(Long timesheetId, ApprovalStatus newStatus) {
        log.info("Updating status for timesheetId={} to {}", timesheetId, newStatus);

        TimesheetEntry entry = timesheetRepository.findById(timesheetId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Timesheet not found: " + timesheetId
            ));

        validateTransition(entry.getStatus(), newStatus);
        entry.setStatus(newStatus);
        if (newStatus == ApprovalStatus.SUBMITTED) {
            entry.setSubmittedAt(Instant.now());
        }
        TimesheetEntry saved = timesheetRepository.save(entry);
        log.info("Status updated for timesheetId={}: {} -> {}", timesheetId, entry.getStatus(), newStatus);

        // Sync to billing system when approved (non-blocking)
        if (newStatus == ApprovalStatus.APPROVED) {
            billingService.syncApprovedTimesheet(saved);
        }

        return toResponseDTO(saved);
    }

    private void validateTransition(ApprovalStatus current, ApprovalStatus target) {
        switch (current) {
            case DRAFT -> {
                if (target != ApprovalStatus.SUBMITTED)
                    throw new InvalidStateException(
                        "Cannot transition from DRAFT to " + target + ". Only SUBMITTED is allowed.");
            }
            case SUBMITTED -> {
                if (target != ApprovalStatus.APPROVED && target != ApprovalStatus.REJECTED)
                    throw new InvalidStateException(
                        "Cannot transition from SUBMITTED to " + target + ". Only APPROVED or REJECTED is allowed.");
            }
            default -> throw new InvalidStateException(
                "Cannot transition from " + current + " to " + target + ". Status is final.");
        }
    }

    private TimesheetResponseDTO toResponseDTO(TimesheetEntry entry) {
        return new TimesheetResponseDTO(
            entry.getId(),
            entry.getUser().getName(),
            entry.getWorkDate(),
            entry.getHoursWorked(),
            entry.getProjectCode(),
            entry.getDescription(),
            entry.getStatus().name()
        );
    }
}
