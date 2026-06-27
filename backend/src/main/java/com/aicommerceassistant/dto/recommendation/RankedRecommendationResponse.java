package com.aicommerceassistant.dto.recommendation;

import com.aicommerceassistant.dto.product.ProductMatchGroupResponse;

import java.math.BigDecimal;

public record RankedRecommendationResponse(
        int rank,
        BigDecimal finalScore,
        RecommendationScoreBreakdown breakdown,
        String explanation,
        ProductMatchGroupResponse productGroup
) {
}