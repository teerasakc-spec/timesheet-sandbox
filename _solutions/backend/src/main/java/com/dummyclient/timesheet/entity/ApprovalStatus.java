package com.dummyclient.timesheet.entity;

/**
 * Approval status for timesheet entries.
 *
 * Lifecycle: DRAFT → SUBMITTED → APPROVED / REJECTED
 */
public enum ApprovalStatus {
    DRAFT,
    SUBMITTED,
    APPROVED,
    REJECTED
}
