package com.dummyclient.timesheet.dto;

import java.time.LocalDate;

/**
 * DTO for the external Billing API request body.
 * Used by BillingService to sync approved timesheets.
 */
public record BillingRequestDTO(
    String employeeId,
    String projectCode,
    LocalDate workDate,
    Double hoursWorked
) {}
