package com.longmao.league.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationRulesTest {
    @Test
    void rejectsWeakPasswords() {
        assertThrows(IllegalArgumentException.class, () -> ValidationRules.requireMinimumPassword("short1"));
    }

    @Test
    void rejectsOffGranularityBooking() {
        Instant start = Instant.parse("2026-05-08T10:15:00Z");
        Instant end = Instant.parse("2026-05-08T11:00:00Z");
        assertThrows(IllegalArgumentException.class, () -> ValidationRules.requireThirtyMinuteGranularity(start, end));
    }
}
