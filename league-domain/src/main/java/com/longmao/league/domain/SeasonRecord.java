package com.longmao.league.domain;

import java.time.Instant;

public record SeasonRecord(
        String id,
        String seasonCode,
        String leagueCode,
        String name,
        LifecycleStatus status,
        boolean rosterLocked,
        Instant createdAt,
        Instant updatedAt
) {
    public SeasonRecord withStatus(LifecycleStatus newStatus, Instant now) {
        return new SeasonRecord(id, seasonCode, leagueCode, name, newStatus, rosterLocked, createdAt, now);
    }

    public SeasonRecord locked(Instant now) {
        return new SeasonRecord(id, seasonCode, leagueCode, name, LifecycleStatus.LOCKED, true, createdAt, now);
    }
}
