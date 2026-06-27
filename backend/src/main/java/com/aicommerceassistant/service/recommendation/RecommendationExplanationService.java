package com.aicommerceassistant.service.recommendation;

import com.aicommerceassistant.dto.product.ProductMatchGroupResponse;
import com.aicommerceassistant.dto.recommendation.RecommendationScoreBreakdown;

public interface RecommendationExplanationService {

    String explain(ProductMatchGroupResponse group, RecommendationScoreBreakdown breakdown, double similarityScore);
}