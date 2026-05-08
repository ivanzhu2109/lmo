package com.longmao.league.application;

import com.longmao.league.domain.OrderStatus;
import com.longmao.league.domain.ProductRecord;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service
public class ProductService {
    private final InMemoryLeagueStore store;
    private final AuditTrail auditTrail;

    public ProductService(InMemoryLeagueStore store, AuditTrail auditTrail) {
        this.store = store;
        this.auditTrail = auditTrail;
    }

    public ProductRecord create(String sku, String name, int inventory, String actor) {
        if (inventory < 0) {
            throw new IllegalArgumentException("inventory cannot be negative");
        }
        ProductRecord record = new ProductRecord(UUID.randomUUID().toString(), sku, name, inventory, false, Instant.now(), Instant.now());
        store.products.put(record.id(), record);
        auditTrail.record(actor, "product", "create", record.id(), sku);
        return record;
    }

    public ProductRecord adjustInventory(String id, int delta, String actor) {
        ProductRecord product = require(id);
        int updatedInventory = product.inventory() + delta;
        if (updatedInventory < 0) {
            throw new IllegalArgumentException("inventory cannot be negative");
        }
        ProductRecord updated = product.withInventory(updatedInventory, Instant.now());
        store.products.put(id, updated);
        auditTrail.record(actor, "product", "inventory", id, "delta=" + delta);
        return updated;
    }

    public InventoryOrderRecord createOrder(String sku, int quantity, String actor) {
        InventoryOrderRecord order = new InventoryOrderRecord(UUID.randomUUID().toString(), sku, quantity, OrderStatus.PENDING, Instant.now(), null);
        store.orders.put(order.id(), order);
        auditTrail.record(actor, "order", "create", order.id(), sku);
        return order;
    }

    public InventoryOrderRecord confirmOrder(String id, String actor) {
        InventoryOrderRecord order = requireOrder(id);
        if (Duration.between(order.createdAt(), Instant.now()).toMinutes() > 30) {
            InventoryOrderRecord cancelled = order.cancelled();
            store.orders.put(id, cancelled);
            auditTrail.record(actor, "order", "auto-cancel", id, "30m");
            return cancelled;
        }
        InventoryOrderRecord confirmed = order.confirmed(Instant.now());
        store.orders.put(id, confirmed);
        auditTrail.record(actor, "order", "confirm", id, "ok");
        return confirmed;
    }

    public InventoryOrderRecord expireStaleOrder(String id) {
        InventoryOrderRecord order = requireOrder(id);
        if (Duration.between(order.createdAt(), Instant.now()).toMinutes() > 30 && order.status() == OrderStatus.PENDING) {
            InventoryOrderRecord cancelled = order.cancelled();
            store.orders.put(id, cancelled);
            return cancelled;
        }
        return order;
    }

    private ProductRecord require(String id) {
        ProductRecord record = store.products.get(id);
        if (record == null) {
            throw new IllegalArgumentException("product not found");
        }
        return record;
    }

    private InventoryOrderRecord requireOrder(String id) {
        InventoryOrderRecord record = store.orders.get(id);
        if (record == null) {
            throw new IllegalArgumentException("order not found");
        }
        return record;
    }
}
