package com.aicommerceassistant.dto.recommendation;

import com.aicommerceassistant.dto.product.ProductMatchGroupResponse;
import jakarta.validation.constraints.NotEmpty;

import java.math.BigDecimal;
import java.util.List;

public record RecommendationRankingRequest(
        String query,
        BigDecimal maxBudget,
        @NotEmpty List<ProductMatchGroupResponse> groups
) {
}