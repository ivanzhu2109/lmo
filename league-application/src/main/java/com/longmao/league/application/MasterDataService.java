package com.longmao.league.application;

import com.longmao.league.domain.EntityType;
import com.longmao.league.domain.LifecycleStatus;
import com.longmao.league.domain.MasterDataRecord;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class MasterDataService {
    private final InMemoryLeagueStore store;
    private final AuditTrail auditTrail;

    public MasterDataService(InMemoryLeagueStore store, AuditTrail auditTrail) {
        this.store = store;
        this.auditTrail = auditTrail;
    }

    public MasterDataRecord create(EntityType type, String businessCode, String name, String actor) {
        Instant now = Instant.now();
        MasterDataRecord record = new MasterDataRecord(UUID.randomUUID().toString(), businessCode, type, name, LifecycleStatus.DRAFT, now, now, null, null, 1L);
        store.masterData.put(record.id(), record);
        auditTrail.record(actor, "master-data", "create", record.id(), type.name().toLowerCase(Locale.ROOT));
        return record;
    }

    public List<MasterDataRecord> list() {
        return store.masterData.values().stream().filter(record -> record.status() != LifecycleStatus.DELETED).toList();
    }

    public MasterDataRecord updateName(String id, String name, String actor) {
        MasterDataRecord record = require(id);
        MasterDataRecord updated = record.withName(name, Instant.now());
        store.masterData.put(id, updated);
        auditTrail.record(actor, "master-data", "update", id, "name");
        return updated;
    }

    public MasterDataRecord softDelete(String id, String actor) {
        MasterDataRecord record = require(id);
        MasterDataRecord updated = record.deleted(Instant.now());
        store.masterData.put(id, updated);
        auditTrail.record(actor, "master-data", "delete", id, "soft");
        return updated;
    }

    public MasterDataRecord archive(String id, String actor) {
        MasterDataRecord record = require(id);
        MasterDataRecord updated = record.archived(Instant.now());
        store.masterData.put(id, updated);
        auditTrail.record(actor, "master-data", "archive", id, "cycle=180d");
        return updated;
    }

    private MasterDataRecord require(String id) {
        MasterDataRecord record = store.masterData.get(id);
        if (record == null) {
            throw new IllegalArgumentException("master data record not found");
        }
        return record;
    }
}
