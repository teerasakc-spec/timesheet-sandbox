package com.dummyclient.timesheet.dto;

import com.dummyclient.timesheet.entity.ApprovalStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Request DTO for updating a timesheet entry's status.
 * Used by PATCH /api/v1/timesheets/{id}/status
 */
public record StatusUpdateDTO(
    @NotNull ApprovalStatus status
) {}
