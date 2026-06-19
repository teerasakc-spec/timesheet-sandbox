package com.dummyclient.timesheet.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

/**
 * Mock Billing API — simulates the external billing system.
 *
 * In production, this would be a separate microservice.
 * For the workshop, it lives inside the same app so trainees
 * can see the full approval → billing sync flow working end-to-end.
 */
@Slf4j
@RestController
@RequestMapping("/mock/billing/v1")
public class BillingMockController {

    @PostMapping("/entries")
    public ResponseEntity<Map<String, Object>> receiveBillingEntry(
            @RequestHeader(value = "X-API-Key", required = false) String apiKey,
            @RequestBody Map<String, Object> payload) {

        log.info("📥 [Mock Billing] Received entry: {}", payload);

        if (apiKey == null || apiKey.isBlank()) {
            log.warn("📥 [Mock Billing] REJECTED — missing X-API-Key header");
            return ResponseEntity.status(401).body(Map.of(
                "success", false,
                "error", "Missing X-API-Key header"
            ));
        }

        // Simulate processing and return a receipt
        String receiptId = "BILL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        log.info("📥 [Mock Billing] ACCEPTED — receiptId={}", receiptId);

        return ResponseEntity.ok(Map.of(
            "success", true,
            "receiptId", receiptId,
            "processedAt", Instant.now().toString(),
            "message", "Billing entry recorded"
        ));
    }
}
