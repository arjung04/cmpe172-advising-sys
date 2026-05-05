package edu.sjsu.cmpe172.advising.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Mock external Notification Service.
 * Pretends to be a remote REST service that delivers booking confirmations.
 * In production this would be a separate deployed service (email gateway, SMS provider, etc).
 */
@RestController
@RequestMapping("/mock-notification")
public class MockNotificationController {

    private static final Logger log = LoggerFactory.getLogger(MockNotificationController.class);

    private final AtomicInteger counter = new AtomicInteger(1000);
    private final Map<String, String> statusStore = new HashMap<>();

    /**
     * POST /mock-notification/send
     * Accepts a notification request and returns a confirmation ID.
     */
    @PostMapping("/send")
    public Map<String, String> send(@RequestBody Map<String, String> req) {
        String id = "NOTIF-" + counter.incrementAndGet();

        log.info("[MOCK NOTIFICATION] id={} student={} advisor={} time={} service={}",
                id,
                req.get("studentName"),
                req.get("advisorName"),
                req.get("appointmentTime"),
                req.get("serviceType"));

        statusStore.put(id, "QUEUED");

        return Map.of(
                "confirmationId", id,
                "status",         "QUEUED",
                "message",        "Notification accepted for delivery"
        );
    }

    /**
     * GET /mock-notification/status/{id}
     * Check delivery status of a previously sent notification.
     */
    @GetMapping("/status/{id}")
    public Map<String, String> status(@PathVariable String id) {
        String s = statusStore.getOrDefault(id, "UNKNOWN");
        return Map.of("confirmationId", id, "status", s);
    }
}