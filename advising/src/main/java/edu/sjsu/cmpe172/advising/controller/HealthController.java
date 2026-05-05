package edu.sjsu.cmpe172.advising.controller;

import edu.sjsu.cmpe172.advising.service.BookingMetrics;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

/**
 * Health check endpoint for system monitoring.
 * Returns app status, database connectivity, and booking metrics.
 */
@RestController
public class HealthController {

    private final JdbcTemplate   jdbc;
    private final BookingMetrics metrics;

    public HealthController(JdbcTemplate jdbc, BookingMetrics metrics) {
        this.jdbc    = jdbc;
        this.metrics = metrics;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        String dbStatus;
        try {
            jdbc.queryForObject("SELECT 1", Integer.class);
            dbStatus = "UP";
        } catch (Exception e) {
            dbStatus = "DOWN";
        }

        Map<String, Object> body = Map.of(
                "status",           dbStatus.equals("UP") ? "UP" : "DOWN",
                "database",         dbStatus,
                "bookingsLastHour", metrics.getBookingsLastHour(),
                "failedBookings",   metrics.getFailedBookings(),
                "timestamp",        Instant.now().toString()
        );

        return dbStatus.equals("UP")
                ? ResponseEntity.ok(body)
                : ResponseEntity.status(503).body(body);
    }
}