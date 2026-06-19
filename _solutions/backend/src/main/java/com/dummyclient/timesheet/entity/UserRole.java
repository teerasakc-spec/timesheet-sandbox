package com.dummyclient.timesheet.entity;

/**
 * Defines user roles for the approval workflow.
 * EMPLOYEE — can create and submit timesheets.
 * MANAGER  — can approve or reject submitted timesheets.
 */
public enum UserRole {
    EMPLOYEE,
    MANAGER
}
