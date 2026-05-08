package com.longmao.league.domain;

import java.time.Duration;
import java.time.Instant;

public final class ValidationRules {
    private ValidationRules() {
    }

    public static void requireMinimumPassword(String password) {
        if (password == null || password.length() < 8 || !password.matches(".*[A-Za-z].*") || !password.matches(".*\\d.*")) {
            throw new IllegalArgumentException("password must be at least 8 characters and contain letters and numbers");
        }
    }

    public static void requireThirtyMinuteGranularity(Instant startAt, Instant endAt) {
        long start = startAt.getEpochSecond();
        long end = endAt.getEpochSecond();
        if (startAt.isAfter(endAt) || Duration.between(startAt, endAt).toMinutes() <= 0) {
            throw new IllegalArgumentException("booking end must be after start");
        }
        if (start % 1800 != 0 || end % 1800 != 0) {
            throw new IllegalArgumentException("booking times must align to 30 minute granularity");
        }
    }
}
