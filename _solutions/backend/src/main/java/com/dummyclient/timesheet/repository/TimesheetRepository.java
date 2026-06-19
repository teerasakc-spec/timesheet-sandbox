package com.dummyclient.timesheet.repository;

import com.dummyclient.timesheet.entity.TimesheetEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

/**
 * Repository for TimesheetEntry persistence.
 *
 * Includes custom JPQL query for overtime validation:
 *   sumHoursByUserIdAndWorkDate() — returns total hours a user has logged on a given date.
 */
@Repository
public interface TimesheetRepository extends JpaRepository<TimesheetEntry, Long> {

    @Query("SELECT COALESCE(SUM(t.hoursWorked), 0) FROM TimesheetEntry t WHERE t.user.id = :userId AND t.workDate = :workDate")
    Double sumHoursByUserIdAndWorkDate(@Param("userId") Long userId, @Param("workDate") LocalDate workDate);

}
