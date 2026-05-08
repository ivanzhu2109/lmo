package com.longmao.league.web.api;

import com.longmao.league.application.EvaluationService;
import com.longmao.league.application.ReviewRecord;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/evaluations")
public class EvaluationController {
    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @PostMapping
    public ReviewRecord submit(@RequestBody ReviewRequest request) {
        return evaluationService.submit(request.targetType(), request.targetId(), request.rating(), request.imageUrls(), request.content(), request.actor());
    }

    @PostMapping("/like")
    public ReviewRecord like(@RequestBody ReviewActionRequest request) {
        return evaluationService.like(request.reviewId(), request.actor());
    }

    @PostMapping("/report")
    public ReviewRecord report(@RequestBody ReviewActionRequest request) {
        return evaluationService.report(request.reviewId(), request.actor());
    }

    public record ReviewRequest(String targetType, String targetId, int rating, List<String> imageUrls, String content, String actor) {
    }

    public record ReviewActionRequest(String reviewId, String actor) {
    }
}
