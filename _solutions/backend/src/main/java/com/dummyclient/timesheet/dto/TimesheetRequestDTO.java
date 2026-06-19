package com.dummyclient.timesheet.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * Inbound DTO for creating a new timesheet entry.
 */
public record TimesheetRequestDTO(
    @NotNull Long userId,
    @NotNull LocalDate workDate,
    @NotNull @DecimalMin(value = "0.5") @DecimalMax(value = "8.0") Double hoursWorked,
    @NotNull String projectCode,
    String description
) {}
