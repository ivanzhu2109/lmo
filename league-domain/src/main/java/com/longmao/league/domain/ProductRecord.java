package com.longmao.league.domain;

import java.time.Instant;

public record ProductRecord(
        String id,
        String sku,
        String name,
        int inventory,
        boolean marketingEnabled,
        Instant createdAt,
        Instant updatedAt
) {
    public ProductRecord withInventory(int newInventory, Instant now) {
        return new ProductRecord(id, sku, name, newInventory, marketingEnabled, createdAt, now);
    }

    public ProductRecord withMarketingEnabled(boolean enabled, Instant now) {
        return new ProductRecord(id, sku, name, inventory, enabled, createdAt, now);
    }
}
