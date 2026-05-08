package com.longmao.league.web.api;

import com.longmao.league.application.AuditTrail;
import com.longmao.league.application.BackupDrillRecord;
import com.longmao.league.application.BackupService;
import com.longmao.league.application.ExportTaskRecord;
import com.longmao.league.application.InMemoryLeagueStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {
    private final InMemoryLeagueStore store;
    private final AuditTrail auditTrail;
    private final BackupService backupService;

    public AdminController(InMemoryLeagueStore store, AuditTrail auditTrail, BackupService backupService) {
        this.store = store;
        this.auditTrail = auditTrail;
        this.backupService = backupService;
    }

    @GetMapping("/summary")
    public Map<String, Object> summary() {
        return Map.of(
                "masterData", store.masterData.size(),
                "seasons", store.seasons.size(),
                "venueBookings", store.venueBookings.size(),
                "products", store.products.size(),
                "orders", store.orders.size(),
                "reviews", store.reviews.size(),
                "users", store.users.size(),
                "auditTrail", auditTrail.recent().size(),
                "backupDrills", store.backupDrills.size()
        );
    }

    @GetMapping("/audits")
    public List<?> audits() {
        return auditTrail.recent();
    }

    @PostMapping("/export")
    public ExportTaskRecord export(@RequestBody ExportRequest request) {
        if (request.rowCount() > 100_000L) {
            throw new IllegalArgumentException("export rows exceed 100000 per task");
        }
        ExportTaskRecord task = new ExportTaskRecord(UUID.randomUUID().toString(), request.scope(), request.rowCount(), request.masked(), Instant.now(), Instant.now().plusSeconds(30L * 24 * 3600));
        store.exports.add(task);
        return task;
    }

    @PostMapping("/backup-drills")
    public BackupDrillRecord drill(@RequestBody BackupDrillRequest request) {
        return backupService.recordDrill(request.backupType(), request.result());
    }

    public record ExportRequest(String scope, long rowCount, boolean masked) {
    }

    public record BackupDrillRequest(String backupType, String result) {
    }
}
