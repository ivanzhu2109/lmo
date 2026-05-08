package com.longmao.league.application;

import com.longmao.league.domain.Rating;
import com.longmao.league.domain.ReviewVisibility;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class EvaluationService {
    private final InMemoryLeagueStore store;
    private final AuditTrail auditTrail;

    public EvaluationService(InMemoryLeagueStore store, AuditTrail auditTrail) {
        this.store = store;
        this.auditTrail = auditTrail;
    }

    public ReviewRecord submit(String targetType, String targetId, int rating, List<String> images, String content, String actor) {
        Rating safeRating = new Rating(rating);
        ReviewRecord review = new ReviewRecord(UUID.randomUUID().toString(), targetType, targetId, safeRating.value(), images, content, 0, 0, ReviewVisibility.VISIBLE, Instant.now(), Instant.now());
        store.reviews.put(review.id(), review);
        auditTrail.record(actor, "evaluation", "submit", review.id(), targetType);
        return review;
    }

    public ReviewRecord like(String id, String actor) {
        ReviewRecord review = require(id);
        ReviewRecord updated = review.withLikes(review.likes() + 1);
        store.reviews.put(id, updated);
        auditTrail.record(actor, "evaluation", "like", id, "review");
        return updated;
    }

    public ReviewRecord report(String id, String actor) {
        ReviewRecord review = require(id);
        int reports = review.reports() + 1;
        ReviewVisibility visibility = reports >= 3 ? ReviewVisibility.HIDDEN : review.visibility();
        ReviewRecord updated = review.withReports(reports).withVisibility(visibility);
        store.reviews.put(id, updated);
        auditTrail.record(actor, "evaluation", "report", id, "count=" + reports);
        return updated;
    }

    private ReviewRecord require(String id) {
        ReviewRecord review = store.reviews.get(id);
        if (review == null) {
            throw new IllegalArgumentException("review not found");
        }
        return review;
    }
}
