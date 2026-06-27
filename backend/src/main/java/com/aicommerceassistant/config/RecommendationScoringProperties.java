package com.aicommerceassistant.config;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;

@Validated
@ConfigurationProperties(prefix = "recommendation.scoring")
public class RecommendationScoringProperties {

    @DecimalMin("0.0")
    @DecimalMax("1.0")
    private BigDecimal ratingWeight = BigDecimal.valueOf(0.30);

    @DecimalMin("0.0")
    @DecimalMax("1.0")
    private BigDecimal reviewCountWeight = BigDecimal.valueOf(0.25);

    @DecimalMin("0.0")
    @DecimalMax("1.0")
    private BigDecimal priceValueWeight = BigDecimal.valueOf(0.20);

    @DecimalMin("0.0")
    @DecimalMax("1.0")
    private BigDecimal discountWeight = BigDecimal.valueOf(0.10);

    @DecimalMin("0.0")
    @DecimalMax("1.0")
    private BigDecimal deliverySpeedWeight = BigDecimal.valueOf(0.10);

    @DecimalMin("0.0")
    @DecimalMax("1.0")
    private BigDecimal popularityWeight = BigDecimal.valueOf(0.05);

    @NotNull
    private BigDecimal priceReference = BigDecimal.valueOf(50000);

    public BigDecimal getRatingWeight() {
        return ratingWeight;
    }

    public void setRatingWeight(BigDecimal ratingWeight) {
        this.ratingWeight = ratingWeight;
    }

    public BigDecimal getReviewCountWeight() {
        return reviewCountWeight;
    }

    public void setReviewCountWeight(BigDecimal reviewCountWeight) {
        this.reviewCountWeight = reviewCountWeight;
    }

    public BigDecimal getPriceValueWeight() {
        return priceValueWeight;
    }

    public void setPriceValueWeight(BigDecimal priceValueWeight) {
        this.priceValueWeight = priceValueWeight;
    }

    public BigDecimal getDiscountWeight() {
        return discountWeight;
    }

    public void setDiscountWeight(BigDecimal discountWeight) {
        this.discountWeight = discountWeight;
    }

    public BigDecimal getDeliverySpeedWeight() {
        return deliverySpeedWeight;
    }

    public void setDeliverySpeedWeight(BigDecimal deliverySpeedWeight) {
        this.deliverySpeedWeight = deliverySpeedWeight;
    }

    public BigDecimal getPopularityWeight() {
        return popularityWeight;
    }

    public void setPopularityWeight(BigDecimal popularityWeight) {
        this.popularityWeight = popularityWeight;
    }

    public BigDecimal getPriceReference() {
        return priceReference;
    }

    public void setPriceReference(BigDecimal priceReference) {
        this.priceReference = priceReference;
    }
}