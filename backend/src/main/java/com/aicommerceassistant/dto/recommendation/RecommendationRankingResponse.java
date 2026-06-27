package com.aicommerceassistant.dto.recommendation;

import java.util.List;

public record RecommendationRankingResponse(String query, int totalRanked, List<RankedRecommendationResponse> recommendations) {
}