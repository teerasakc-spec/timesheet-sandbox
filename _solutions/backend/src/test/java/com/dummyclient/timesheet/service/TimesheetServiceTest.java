package com.dummyclient.timesheet.service;

import com.dummyclient.timesheet.dto.TimesheetRequestDTO;
import com.dummyclient.timesheet.dto.TimesheetResponseDTO;
import com.dummyclient.timesheet.entity.ApprovalStatus;
import com.dummyclient.timesheet.entity.TimesheetEntry;
import com.dummyclient.timesheet.entity.User;
import com.dummyclient.timesheet.exception.OvertimeLimitException;
import com.dummyclient.timesheet.exception.ResourceNotFoundException;
import com.dummyclient.timesheet.repository.TimesheetRepository;
import com.dummyclient.timesheet.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TimesheetService — covers happy path, boundary, overtime, and user-not-found scenarios.
 */
@ExtendWith(MockitoExtension.class)
class TimesheetServiceTest {

    @Mock
    private TimesheetRepository timesheetRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BillingService billingService;

    @InjectMocks
    private TimesheetService timesheetService;

    private static final LocalDate TEST_DATE = LocalDate.of(2026, 6, 7);
    private static final User TEST_USER = User.builder()
        .id(1L).email("dummy-user@example.com").name("Dummy User").build();

    @Test
    @DisplayName("Happy path: saves entry with status DRAFT and returns correct DTO")
    void saveTimesheet_happyPath_savesAndReturnsDraft() {
        // Given
        TimesheetRequestDTO dto = new TimesheetRequestDTO(1L, TEST_DATE, 5.0, "PROJ-001", "Sprint planning");
        when(userRepository.findById(1L)).thenReturn(Optional.of(TEST_USER));
        when(timesheetRepository.sumHoursByUserIdAndWorkDate(1L, TEST_DATE)).thenReturn(0.0);

        TimesheetEntry savedEntry = TimesheetEntry.builder()
            .id(1L).user(TEST_USER).workDate(TEST_DATE)
            .hoursWorked(5.0).projectCode("PROJ-001").description("Sprint planning")
            .status(ApprovalStatus.DRAFT).build();
        when(timesheetRepository.save(any(TimesheetEntry.class))).thenReturn(savedEntry);

        // When
        TimesheetResponseDTO result = timesheetService.saveTimesheet(dto);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("DRAFT", result.status());
        assertEquals(5.0, result.hoursWorked());
        assertEquals("PROJ-001", result.projectCode());
        assertEquals("Sprint planning", result.description());
        verify(timesheetRepository).save(any(TimesheetEntry.class));
    }

    @Test
    @DisplayName("Boundary: exactly 8 hours total (4 existing + 4 new) should PASS")
    void saveTimesheet_boundary_exactlyEightHours_passes() {
        // Given
        TimesheetRequestDTO dto = new TimesheetRequestDTO(1L, TEST_DATE, 4.0, "PROJ-001", null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(TEST_USER));
        when(timesheetRepository.sumHoursByUserIdAndWorkDate(1L, TEST_DATE)).thenReturn(4.0);

        TimesheetEntry savedEntry = TimesheetEntry.builder()
            .id(2L).user(TEST_USER).workDate(TEST_DATE)
            .hoursWorked(4.0).projectCode("PROJ-001")
            .status(ApprovalStatus.DRAFT).build();
        when(timesheetRepository.save(any(TimesheetEntry.class))).thenReturn(savedEntry);

        // When
        TimesheetResponseDTO result = timesheetService.saveTimesheet(dto);

        // Then
        assertNotNull(result);
        assertEquals("DRAFT", result.status());
        verify(timesheetRepository).save(any(TimesheetEntry.class));
    }

    @Test
    @DisplayName("Overtime: throws OvertimeLimitException when daily total exceeds 8h")
    void saveTimesheet_overtime_throwsException() {
        // Given
        TimesheetRequestDTO dto = new TimesheetRequestDTO(1L, TEST_DATE, 4.0, "PROJ-001", null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(TEST_USER));
        when(timesheetRepository.sumHoursByUserIdAndWorkDate(1L, TEST_DATE)).thenReturn(5.0);

        // When / Then
        OvertimeLimitException ex = assertThrows(
            OvertimeLimitException.class,
            () -> timesheetService.saveTimesheet(dto)
        );
        assertTrue(ex.getMessage().contains("Daily limit exceeded"));
        verify(timesheetRepository, never()).save(any());
    }

    @Test
    @DisplayName("User not found: throws ResourceNotFoundException")
    void saveTimesheet_userNotFound_throwsException() {
        // Given
        TimesheetRequestDTO dto = new TimesheetRequestDTO(999L, TEST_DATE, 2.0, "PROJ-001", null);
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        // When / Then
        ResourceNotFoundException ex = assertThrows(
            ResourceNotFoundException.class,
            () -> timesheetService.saveTimesheet(dto)
        );
        assertTrue(ex.getMessage().contains("999"));
        verify(timesheetRepository, never()).save(any());
    }

    @Test
    @DisplayName("Status check: saved entry always has status DRAFT regardless of input")
    void saveTimesheet_statusAlwaysDraft() {
        // Given
        TimesheetRequestDTO dto = new TimesheetRequestDTO(1L, TEST_DATE, 3.0, "PROJ-002", "Design review");
        when(userRepository.findById(1L)).thenReturn(Optional.of(TEST_USER));
        when(timesheetRepository.sumHoursByUserIdAndWorkDate(1L, TEST_DATE)).thenReturn(0.0);

        TimesheetEntry savedEntry = TimesheetEntry.builder()
            .id(3L).user(TEST_USER).workDate(TEST_DATE)
            .hoursWorked(3.0).projectCode("PROJ-002").description("Design review")
            .status(ApprovalStatus.DRAFT).build();
        when(timesheetRepository.save(any(TimesheetEntry.class))).thenReturn(savedEntry);

        // When
        TimesheetResponseDTO result = timesheetService.saveTimesheet(dto);

        // Then
        assertEquals("DRAFT", result.status());
    }
}
