package com.aicommerceassistant.dto.recommendation;

import java.math.BigDecimal;

public record RecommendationScoreBreakdown(
        BigDecimal ratingScore,
        BigDecimal reviewCountScore,
        BigDecimal priceValueScore,
        BigDecimal discountScore,
        BigDecimal deliverySpeedScore,
        BigDecimal popularityScore
) {
}