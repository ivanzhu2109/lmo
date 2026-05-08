package com.longmao.league.application;

import com.longmao.league.domain.ReviewVisibility;

import java.time.Instant;
import java.util.List;

public record ReviewRecord(
        String id,
        String targetType,
        String targetId,
        int rating,
        List<String> imageUrls,
        String content,
        int likes,
        int reports,
        ReviewVisibility visibility,
        Instant createdAt,
        Instant updatedAt
) {
    public ReviewRecord withLikes(int newLikes) {
        return new ReviewRecord(id, targetType, targetId, rating, imageUrls, content, newLikes, reports, visibility, createdAt, Instant.now());
    }

    public ReviewRecord withReports(int newReports) {
        return new ReviewRecord(id, targetType, targetId, rating, imageUrls, content, likes, newReports, visibility, createdAt, Instant.now());
    }

    public ReviewRecord withVisibility(ReviewVisibility newVisibility) {
        return new ReviewRecord(id, targetType, targetId, rating, imageUrls, content, likes, reports, newVisibility, createdAt, Instant.now());
    }
}
