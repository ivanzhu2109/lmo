package com.longmao.league.application;

import com.longmao.league.domain.AuditEntry;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class AuditTrail {
    private final List<AuditEntry> entries = new CopyOnWriteArrayList<>();

    public AuditEntry record(String actor, String domain, String action, String targetId, String detail) {
        AuditEntry entry = new AuditEntry(UUID.randomUUID().toString(), actor, domain, action, targetId, Instant.now(), detail);
        entries.add(entry);
        return entry;
    }

    public List<AuditEntry> recent() {
        return Collections.unmodifiableList(new ArrayList<>(entries));
    }
}
