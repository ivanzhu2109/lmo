package com.longmao.league.application;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class BackupService {
    private final InMemoryLeagueStore store;

    public BackupService(InMemoryLeagueStore store) {
        this.store = store;
    }

    public BackupDrillRecord recordDrill(String backupType, String result) {
        BackupDrillRecord record = new BackupDrillRecord(UUID.randomUUID().toString(), backupType, Instant.now(), result);
        store.backupDrills.add(record);
        return record;
    }
}
