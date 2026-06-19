package com.dummyclient.timesheet.repository;

import com.dummyclient.timesheet.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for User entity.
 * Required by TimesheetService.saveTimesheet() to look up users.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
