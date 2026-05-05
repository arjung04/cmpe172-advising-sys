package edu.sjsu.cmpe172.advising.service;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Simple in-memory metrics for system observability.
 * Tracks bookings per hour and total failed bookings.
 */
@Component
public class BookingMetrics {

    private final AtomicLong bookingsLastHour = new AtomicLong(0);
    private final AtomicLong failedBookings   = new AtomicLong(0);
    private volatile Instant windowStart      = Instant.now();

    public void recordBooking() {
        rollWindowIfNeeded();
        bookingsLastHour.incrementAndGet();
    }

    public void recordFailedBooking() {
        failedBookings.incrementAndGet();
    }

    public long getBookingsLastHour() {
        rollWindowIfNeeded();
        return bookingsLastHour.get();
    }

    public long getFailedBookings() {
        return failedBookings.get();
    }

    private void rollWindowIfNeeded() {
        if (Instant.now().isAfter(windowStart.plusSeconds(3600))) {
            bookingsLastHour.set(0);
            windowStart = Instant.now();
        }
    }
}