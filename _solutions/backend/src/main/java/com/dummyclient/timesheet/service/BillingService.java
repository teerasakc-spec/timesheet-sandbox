package com.dummyclient.timesheet.service;

import com.dummyclient.timesheet.dto.BillingRequestDTO;
import com.dummyclient.timesheet.entity.TimesheetEntry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * Syncs approved timesheets to the external Billing API.
 * Credentials are injected via @Value — never hardcoded.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BillingService {

    // ✅ SECURE: Injected from application.properties / ENV var. Never hardcoded.
    @Value("${billing.api.url}")
    private String billingApiUrl;

    @Value("${billing.api.key}")
    private String billingApiKey;

    // ✅ SECURE: Injected Spring bean from AppConfig, not instantiated inline.
    private final RestTemplate restTemplate;

    public void syncApprovedTimesheet(TimesheetEntry entry) {
        log.info("Billing sync start for timesheetId={}", entry.getId());

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-Key", billingApiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        BillingRequestDTO payload = new BillingRequestDTO(
            entry.getUser().getEmail(), // using email as employeeId proxy
            entry.getProjectCode(),
            entry.getWorkDate(),
            entry.getHoursWorked()
        );

        HttpEntity<BillingRequestDTO> request = new HttpEntity<>(payload, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                billingApiUrl, request, String.class
            );
            // ✅ Log only non-sensitive identifiers, no PII
            log.info("Billing sync successful for timesheetId={}, status={}",
                entry.getId(), response.getStatusCode());
        } catch (Exception e) {
            // ✅ Non-blocking: log error but do not re-throw (approval stands)
            log.error("Billing sync failed for timesheetId={}. Reason: {}",
                entry.getId(), e.getMessage());
        }
    }
}
