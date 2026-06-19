package com.dummyclient.timesheet.controller;

import com.dummyclient.timesheet.dto.ApiResponse;
import com.dummyclient.timesheet.dto.StatusUpdateDTO;
import com.dummyclient.timesheet.dto.TimesheetRequestDTO;
import com.dummyclient.timesheet.dto.TimesheetResponseDTO;
import com.dummyclient.timesheet.service.TimesheetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Timesheet operations.
 */
@Slf4j
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/timesheets")
@RequiredArgsConstructor
public class TimesheetController {

    private final TimesheetService timesheetService;

    @PostMapping
    public ResponseEntity<ApiResponse<TimesheetResponseDTO>> createTimesheet(
            @Valid @RequestBody TimesheetRequestDTO dto) {
        log.info("POST /api/v1/timesheets — userId={}", dto.userId());
        TimesheetResponseDTO response = timesheetService.saveTimesheet(dto);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TimesheetResponseDTO>>> getAllTimesheets() {
        log.info("GET /api/v1/timesheets");
        List<TimesheetResponseDTO> timesheets = timesheetService.getAllTimesheets();
        return ResponseEntity.ok(ApiResponse.success(timesheets));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<TimesheetResponseDTO>> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateDTO dto) {
        log.info("PATCH /api/v1/timesheets/{}/status — newStatus={}", id, dto.status());
        TimesheetResponseDTO response = timesheetService.updateStatus(id, dto.status());
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
