package com.longmao.league.web.api;

import com.longmao.league.application.MasterDataService;
import com.longmao.league.domain.EntityType;
import com.longmao.league.domain.MasterDataRecord;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/master-data")
public class MasterDataController {
    private final MasterDataService service;

    public MasterDataController(MasterDataService service) {
        this.service = service;
    }

    @PostMapping
    public MasterDataRecord create(@RequestBody MasterDataRequest request) {
        return service.create(request.type(), request.businessCode(), request.name(), request.actor());
    }

    @GetMapping
    public List<MasterDataRecord> list() {
        return service.list();
    }

    @PatchMapping("/name")
    public MasterDataRecord updateName(@RequestBody UpdateNameRequest request) {
        return service.updateName(request.id(), request.name(), request.actor());
    }

    @DeleteMapping
    public MasterDataRecord delete(@RequestBody ChangeRequest request) {
        return service.softDelete(request.id(), request.actor());
    }

    @PostMapping("/archive")
    public MasterDataRecord archive(@RequestBody ChangeRequest request) {
        return service.archive(request.id(), request.actor());
    }

    public record MasterDataRequest(EntityType type, String businessCode, String name, String actor) {
    }

    public record UpdateNameRequest(String id, String name, String actor) {
    }

    public record ChangeRequest(String id, String actor) {
    }
}
