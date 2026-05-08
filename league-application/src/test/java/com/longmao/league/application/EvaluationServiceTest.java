package com.longmao.league.application;

import com.longmao.league.domain.ReviewVisibility;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EvaluationServiceTest {
    @Test
    void hidesReviewAfterThreeReports() {
        InMemoryLeagueStore store = new InMemoryLeagueStore();
        EvaluationService service = new EvaluationService(store, new AuditTrail());
        ReviewRecord created = service.submit("club", "c1", 5, List.of(), "good", "alice");
        service.report(created.id(), "bob");
        service.report(created.id(), "carl");
        ReviewRecord hidden = service.report(created.id(), "dana");
        assertEquals(ReviewVisibility.HIDDEN, hidden.visibility());
    }
}
