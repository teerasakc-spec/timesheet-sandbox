package com.dummyclient.timesheet.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Represents an employee who can submit timesheets.
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String name;

    /**
     * Internal employee identifier for billing integration.
     */
    @Column(unique = true)
    private String employeeId;

    /**
     * Role determines permissions: EMPLOYEE can submit, MANAGER can approve/reject.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private UserRole role = UserRole.EMPLOYEE;
}
