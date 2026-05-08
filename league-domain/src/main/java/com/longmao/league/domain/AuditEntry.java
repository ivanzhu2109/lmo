package com.longmao.league.domain;

import java.time.Instant;

public record AuditEntry(
        String id,
        String actor,
        String domain,
        String action,
        String targetId,
        Instant occurredAt,
        String detail
) {
}
