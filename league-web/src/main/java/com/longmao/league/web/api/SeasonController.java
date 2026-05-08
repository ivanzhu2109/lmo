package com.longmao.league.web.api;

import com.longmao.league.application.SeasonService;
import com.longmao.league.domain.SeasonRecord;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/seasons")
public class SeasonController {
    private final SeasonService service;

    public SeasonController(SeasonService service) {
        this.service = service;
    }

    @PostMapping
    public SeasonRecord create(@RequestBody SeasonRequest request) {
        return service.create(request.seasonCode(), request.leagueCode(), request.name(), request.actor());
    }

    @PostMapping("/roster")
    public SeasonRecord submitRoster(@RequestBody ChangeRequest request) {
        return service.submitRoster(request.id(), request.actor());
    }

    @PostMapping("/lock")
    public SeasonRecord lock(@RequestBody ChangeRequest request) {
        return service.lock(request.id(), request.actor());
    }

    public record SeasonRequest(String seasonCode, String leagueCode, String name, String actor) {
    }

    public record ChangeRequest(String id, String actor) {
    }
}
