package com.aicommerceassistant.service.recommendation.impl;

import com.aicommerceassistant.config.RecommendationScoringProperties;
import com.aicommerceassistant.dto.product.ProductMatchGroupResponse;
import com.aicommerceassistant.dto.product.ProductResponse;
import com.aicommerceassistant.dto.recommendation.RankedRecommendationResponse;
import com.aicommerceassistant.dto.recommendation.RecommendationRankingRequest;
import com.aicommerceassistant.dto.recommendation.RecommendationRankingResponse;
import com.aicommerceassistant.dto.recommendation.RecommendationScoreBreakdown;
import com.aicommerceassistant.service.recommendation.RecommendationExplanationService;
import com.aicommerceassistant.service.recommendation.RecommendationScoringService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

@Service
public class WeightedRecommendationScoringService implements RecommendationScoringService {

    private final RecommendationScoringProperties properties;
    private final RecommendationExplanationService explanationService;

    public WeightedRecommendationScoringService(RecommendationScoringProperties properties,
                                                 RecommendationExplanationService explanationService) {
        this.properties = properties;
        this.explanationService = explanationService;
    }

    @Override
    public RecommendationRankingResponse rank(RecommendationRankingRequest request) {
        List<RankedRecommendationResponse> scored = request.groups().stream()
                .map(group -> scoreGroup(group, request.maxBudget()))
                .toList();

        List<RankedRecommendationResponse> ranked = new java.util.ArrayList<>(scored);
        ranked.sort(Comparator.comparing(RankedRecommendationResponse::finalScore).reversed());

        for (int index = 0; index < ranked.size(); index++) {
            RankedRecommendationResponse item = ranked.get(index);
            ranked.set(index, new RankedRecommendationResponse(
                index + 1,
                item.finalScore(),
                item.breakdown(),
                item.explanation(),
                item.productGroup()));
        }

        return new RecommendationRankingResponse(request.query(), ranked.size(), ranked);
    }

    private RankedRecommendationResponse scoreGroup(ProductMatchGroupResponse group, BigDecimal budget) {
        ProductResponse product = group.canonicalProduct();

        BigDecimal ratingScore = normalizeRating(product.rating());
        BigDecimal reviewCountScore = normalizeReviewCount(product.reviewCount());
        BigDecimal priceValueScore = normalizePriceValue(product.price(), budget);
        BigDecimal discountScore = normalizeDiscount(product.discountPercent());
        BigDecimal deliverySpeedScore = normalizeDeliverySpeed(product.deliveryDays());
        BigDecimal popularityScore = normalizePopularity(product.reviewCount(), group.variants().size());

        BigDecimal finalScore = ratingScore.multiply(properties.getRatingWeight())
                .add(reviewCountScore.multiply(properties.getReviewCountWeight()))
                .add(priceValueScore.multiply(properties.getPriceValueWeight()))
                .add(discountScore.multiply(properties.getDiscountWeight()))
                .add(deliverySpeedScore.multiply(properties.getDeliverySpeedWeight()))
                .add(popularityScore.multiply(properties.getPopularityWeight()))
                .setScale(4, RoundingMode.HALF_UP);

        RecommendationScoreBreakdown breakdown = new RecommendationScoreBreakdown(
                ratingScore,
                reviewCountScore,
                priceValueScore,
                discountScore,
                deliverySpeedScore,
                popularityScore);

        String explanation = explanationService.explain(group, breakdown, group.similarityScore());

        return new RankedRecommendationResponse(0, finalScore, breakdown, explanation, group);
    }

    private BigDecimal normalizeRating(Double rating) {
        if (rating == null) {
            return BigDecimal.ZERO;
        }
        return BigDecimal.valueOf(Math.min(Math.max(rating / 5.0, 0.0), 1.0)).setScale(4, RoundingMode.HALF_UP);
    }

    private BigDecimal normalizeReviewCount(Integer reviewCount) {
        if (reviewCount == null || reviewCount <= 0) {
            return BigDecimal.ZERO;
        }
        double normalized = Math.log10(reviewCount + 1.0) / Math.log10(10000.0 + 1.0);
        return BigDecimal.valueOf(Math.min(normalized, 1.0)).setScale(4, RoundingMode.HALF_UP);
    }

    private BigDecimal normalizePriceValue(BigDecimal price, BigDecimal budget) {
        if (price == null) {
            return BigDecimal.ZERO;
        }
        if (budget != null && budget.compareTo(BigDecimal.ZERO) > 0) {
            if (price.compareTo(budget) > 0) {
                return BigDecimal.ZERO;
            }
            BigDecimal closeness = BigDecimal.ONE.subtract(price.divide(budget, 4, RoundingMode.HALF_UP));
            return closeness.max(BigDecimal.ZERO).setScale(4, RoundingMode.HALF_UP);
        }

        BigDecimal reference = properties.getPriceReference();
        BigDecimal score = BigDecimal.ONE.subtract(price.divide(reference, 4, RoundingMode.HALF_UP));
        return score.max(BigDecimal.ZERO).min(BigDecimal.ONE).setScale(4, RoundingMode.HALF_UP);
    }

    private BigDecimal normalizeDiscount(BigDecimal discountPercent) {
        if (discountPercent == null) {
            return BigDecimal.ZERO;
        }
        return discountPercent.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP).min(BigDecimal.ONE);
    }

    private BigDecimal normalizeDeliverySpeed(Integer deliveryDays) {
        if (deliveryDays == null || deliveryDays <= 0) {
            return BigDecimal.ZERO;
        }
        double normalized = 1.0 / (1.0 + (deliveryDays / 5.0));
        return BigDecimal.valueOf(normalized).setScale(4, RoundingMode.HALF_UP);
    }

    private BigDecimal normalizePopularity(Integer reviewCount, int variantCount) {
        BigDecimal reviewComponent = normalizeReviewCount(reviewCount);
        BigDecimal coverageComponent = BigDecimal.valueOf(Math.min(variantCount / 4.0, 1.0)).setScale(4, RoundingMode.HALF_UP);
        return reviewComponent.multiply(BigDecimal.valueOf(0.7))
                .add(coverageComponent.multiply(BigDecimal.valueOf(0.3)))
                .setScale(4, RoundingMode.HALF_UP);
    }

}