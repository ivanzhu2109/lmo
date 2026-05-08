package com.longmao.league.application;

import com.longmao.league.domain.LifecycleStatus;
import com.longmao.league.domain.SeasonRecord;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class SeasonService {
    private final InMemoryLeagueStore store;
    private final AuditTrail auditTrail;

    public SeasonService(InMemoryLeagueStore store, AuditTrail auditTrail) {
        this.store = store;
        this.auditTrail = auditTrail;
    }

    public SeasonRecord create(String seasonCode, String leagueCode, String name, String actor) {
        SeasonRecord record = new SeasonRecord(UUID.randomUUID().toString(), seasonCode, leagueCode, name, LifecycleStatus.DRAFT, false, Instant.now(), Instant.now());
        store.seasons.put(record.id(), record);
        auditTrail.record(actor, "season", "create", record.id(), seasonCode);
        return record;
    }

    public SeasonRecord submitRoster(String id, String actor) {
        SeasonRecord record = require(id);
        SeasonRecord updated = record.withStatus(LifecycleStatus.ACTIVE, Instant.now());
        store.seasons.put(id, updated);
        auditTrail.record(actor, "season", "submit-roster", id, "active");
        return updated;
    }

    public SeasonRecord lock(String id, String actor) {
        SeasonRecord record = require(id);
        SeasonRecord updated = record.locked(Instant.now());
        store.seasons.put(id, updated);
        auditTrail.record(actor, "season", "lock", id, "roster");
        return updated;
    }

    private SeasonRecord require(String id) {
        SeasonRecord record = store.seasons.get(id);
        if (record == null) {
            throw new IllegalArgumentException("season not found");
        }
        return record;
    }
}
