package com.aicommerceassistant.service.recommendation.impl;

import com.aicommerceassistant.dto.product.ProductMatchGroupResponse;
import com.aicommerceassistant.dto.product.ProductResponse;
import com.aicommerceassistant.dto.recommendation.RecommendationScoreBreakdown;
import com.aicommerceassistant.service.recommendation.RecommendationExplanationService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DefaultRecommendationExplanationService implements RecommendationExplanationService {

    @Override
    public String explain(ProductMatchGroupResponse group, RecommendationScoreBreakdown breakdown, double similarityScore) {
        ProductResponse product = group.canonicalProduct();
        List<String> reasons = new ArrayList<>();

        if (product.rating() != null && product.rating() >= 4.2) {
            reasons.add("strong customer rating");
        }
        if (product.reviewCount() != null && product.reviewCount() >= 500) {
            reasons.add("healthy review volume");
        }
        if (product.discountPercent() != null && product.discountPercent().doubleValue() >= 15.0) {
            reasons.add("competitive discount");
        }
        if (product.deliveryDays() != null && product.deliveryDays() <= 3) {
            reasons.add("fast delivery");
        }
        if (group.variants().size() > 1) {
            reasons.add("validated across multiple stores");
        }

        if (reasons.isEmpty()) {
            reasons.add("balanced score across quality and value signals");
        }

        return "Recommended because it combines " + String.join(", ", reasons)
                + " with similarity " + String.format("%.2f", similarityScore)
                + " and a score profile of rating=" + breakdown.ratingScore()
                + ", reviews=" + breakdown.reviewCountScore()
                + ", value=" + breakdown.priceValueScore() + ".";
    }
}