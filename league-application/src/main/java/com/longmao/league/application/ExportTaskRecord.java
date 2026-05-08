package com.longmao.league.application;

import java.time.Instant;

public record ExportTaskRecord(
        String id,
        String scope,
        long rowCount,
        boolean masked,
        Instant createdAt,
        Instant expiresAt
) {
}
