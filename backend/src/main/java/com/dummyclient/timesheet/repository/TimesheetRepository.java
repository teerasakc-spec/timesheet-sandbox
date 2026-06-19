package com.dummyclient.timesheet.repository;

import com.dummyclient.timesheet.entity.TimesheetEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for TimesheetEntry persistence.
 *
 * Spring Data JPA auto-generates standard CRUD operations:
 *   save(), findById(), findAll(), deleteById(), etc.
 *
 * TODO (Workshop Task — Part 3, Morning Session):
 * Add a custom query method to support overtime validation in TimesheetService:
 *
 *   Optional<Double> sumHoursByUserAndDate(Long userId, LocalDate workDate);
 *
 * Hint: Use @Query with JPQL, or follow Spring Data naming conventions.
 */
@Repository
public interface TimesheetRepository extends JpaRepository<TimesheetEntry, Long> {

    // ← Attendees will add custom query methods here using AI

}
