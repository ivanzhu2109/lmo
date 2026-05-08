package com.longmao.league.application;

import java.time.Instant;

public record BackupDrillRecord(
        String id,
        String backupType,
        Instant drilledAt,
        String result
) {
}
