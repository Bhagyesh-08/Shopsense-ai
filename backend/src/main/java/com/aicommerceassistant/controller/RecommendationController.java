package com.aicommerceassistant.controller;

import com.aicommerceassistant.dto.recommendation.RecommendationRankingRequest;
import com.aicommerceassistant.dto.recommendation.RecommendationRankingResponse;
import com.aicommerceassistant.service.recommendation.RecommendationScoringService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/recommendations")
public class RecommendationController {

    private final RecommendationScoringService recommendationScoringService;

    public RecommendationController(RecommendationScoringService recommendationScoringService) {
        this.recommendationScoringService = recommendationScoringService;
    }

    @PostMapping("/rank")
    public RecommendationRankingResponse rank(@Valid @RequestBody RecommendationRankingRequest request) {
        return recommendationScoringService.rank(request);
    }
}