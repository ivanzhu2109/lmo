package com.longmao.league.domain;

import java.time.Instant;

public record VenueBookingRecord(
        String id,
        String venueCode,
        Instant startAt,
        Instant endAt,
        LifecycleStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public VenueBookingRecord confirmed(Instant now) {
        return new VenueBookingRecord(id, venueCode, startAt, endAt, LifecycleStatus.ACTIVE, createdAt, now);
    }

    public VenueBookingRecord cancelled(Instant now) {
        return new VenueBookingRecord(id, venueCode, startAt, endAt, LifecycleStatus.SUSPENDED, createdAt, now);
    }
}
