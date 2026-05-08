package com.longmao.league.application;

import com.longmao.league.domain.OrderStatus;

import java.time.Instant;

public record InventoryOrderRecord(
        String id,
        String sku,
        int quantity,
        OrderStatus status,
        Instant createdAt,
        Instant confirmedAt
) {
    public InventoryOrderRecord confirmed(Instant now) {
        return new InventoryOrderRecord(id, sku, quantity, OrderStatus.CONFIRMED, createdAt, now);
    }

    public InventoryOrderRecord cancelled() {
        return new InventoryOrderRecord(id, sku, quantity, OrderStatus.CANCELLED, createdAt, confirmedAt);
    }
}
