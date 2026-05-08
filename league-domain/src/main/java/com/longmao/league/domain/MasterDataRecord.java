package com.longmao.league.domain;

import java.time.Instant;

public record MasterDataRecord(
        String id,
        String businessCode,
        EntityType type,
        String name,
        LifecycleStatus status,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt,
        Instant archivedAt,
        long version
) {
    public MasterDataRecord withName(String newName, Instant now) {
        return new MasterDataRecord(id, businessCode, type, newName, status, createdAt, now, deletedAt, archivedAt, version + 1);
    }

    public MasterDataRecord withStatus(LifecycleStatus newStatus, Instant now) {
        return new MasterDataRecord(id, businessCode, type, name, newStatus, createdAt, now, deletedAt, archivedAt, version + 1);
    }

    public MasterDataRecord deleted(Instant now) {
        return new MasterDataRecord(id, businessCode, type, name, LifecycleStatus.DELETED, createdAt, now, now, archivedAt, version + 1);
    }

    public MasterDataRecord archived(Instant now) {
        return new MasterDataRecord(id, businessCode, type, name, LifecycleStatus.ARCHIVED, createdAt, now, deletedAt, now, version + 1);
    }
}
