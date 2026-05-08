package com.longmao.league.web.api;

import com.longmao.league.application.InventoryOrderRecord;
import com.longmao.league.application.ProductService;
import com.longmao.league.domain.ProductRecord;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ProductRecord create(@RequestBody CreateProductRequest request) {
        return service.create(request.sku(), request.name(), request.inventory(), request.actor());
    }

    @PatchMapping("/inventory")
    public ProductRecord adjustInventory(@RequestBody AdjustInventoryRequest request) {
        return service.adjustInventory(request.id(), request.delta(), request.actor());
    }

    @PostMapping("/orders")
    public InventoryOrderRecord createOrder(@RequestBody CreateOrderRequest request) {
        return service.createOrder(request.sku(), request.quantity(), request.actor());
    }

    @PostMapping("/orders/confirm")
    public InventoryOrderRecord confirmOrder(@RequestBody ConfirmOrderRequest request) {
        return service.confirmOrder(request.orderId(), request.actor());
    }

    public record CreateProductRequest(String sku, String name, int inventory, String actor) {
    }

    public record AdjustInventoryRequest(String id, int delta, String actor) {
    }

    public record CreateOrderRequest(String sku, int quantity, String actor) {
    }

    public record ConfirmOrderRequest(String orderId, String actor) {
    }
}
