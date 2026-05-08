package com.longmao.league.application;

import com.longmao.league.domain.LifecycleStatus;
import com.longmao.league.domain.ValidationRules;
import com.longmao.league.domain.VenueBookingRecord;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class VenueService {
    private final InMemoryLeagueStore store;
    private final AuditTrail auditTrail;

    public VenueService(InMemoryLeagueStore store, AuditTrail auditTrail) {
        this.store = store;
        this.auditTrail = auditTrail;
    }

    public VenueBookingRecord register(String venueCode, Instant startAt, Instant endAt, String actor) {
        ValidationRules.requireThirtyMinuteGranularity(startAt, endAt);
        for (VenueBookingRecord booking : store.venueBookings.values()) {
            boolean sameVenue = booking.venueCode().equals(venueCode);
            boolean overlaps = startAt.isBefore(booking.endAt()) && endAt.isAfter(booking.startAt());
            if (sameVenue && overlaps && booking.status() != LifecycleStatus.DELETED) {
                throw new IllegalArgumentException("duplicate venue booking in the same time slot");
            }
        }
        VenueBookingRecord record = new VenueBookingRecord(UUID.randomUUID().toString(), venueCode, startAt, endAt, LifecycleStatus.ACTIVE, Instant.now(), Instant.now());
        store.venueBookings.put(record.id(), record);
        auditTrail.record(actor, "venue", "register", record.id(), venueCode);
        return record;
    }
}
