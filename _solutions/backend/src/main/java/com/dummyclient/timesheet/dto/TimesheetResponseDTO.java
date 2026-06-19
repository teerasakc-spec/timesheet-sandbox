package com.dummyclient.timesheet.dto;

import java.time.LocalDate;

/**
 * Outbound DTO for returning timesheet entry data to the client.
 */
public record TimesheetResponseDTO(
    Long id,
    String userName,
    LocalDate workDate,
    Double hoursWorked,
    String projectCode,
    String description,
    String status
) {}
