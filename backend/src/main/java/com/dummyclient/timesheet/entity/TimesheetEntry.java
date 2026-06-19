package com.dummyclient.timesheet.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

/**
 * Represents a single timesheet entry submitted by a user.
 *
 * Status lifecycle: DRAFT → SUBMITTED → APPROVED / REJECTED
 */
@Entity
@Table(name = "timesheet_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimesheetEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The employee who owns this timesheet entry.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /**
     * The date the work was performed.
     */
    @Column(nullable = false)
    private LocalDate workDate;

    /**
     * Number of hours worked. Must be between 0.5 and 8.0.
     */
    @Column(nullable = false)
    private Double hoursWorked;

    /**
     * Internal project code for billing purposes.
     */
    @Column(nullable = false, length = 20)
    private String projectCode;

    /**
     * Free-text description of the work performed.
     */
    @Column(length = 500)
    private String description;

    /**
     * Approval status lifecycle: DRAFT → SUBMITTED → APPROVED / REJECTED
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ApprovalStatus status = ApprovalStatus.DRAFT;

    /**
     * Timestamp of when the entry was submitted for approval.
     * Set automatically when status transitions from DRAFT → SUBMITTED.
     */
    private Instant submittedAt;
}
