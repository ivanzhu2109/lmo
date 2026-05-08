package com.longmao.league.web.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class StatusController {
    @GetMapping("/ping")
    public Map<String, Object> ping() {
        return Map.of("ok", true, "timestamp", Instant.now().toString());
    }
}
