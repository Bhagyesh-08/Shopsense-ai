package com.aicommerceassistant.service.recommendation;

import com.aicommerceassistant.dto.recommendation.RecommendationRankingRequest;
import com.aicommerceassistant.dto.recommendation.RecommendationRankingResponse;

public interface RecommendationScoringService {

    RecommendationRankingResponse rank(RecommendationRankingRequest request);
}