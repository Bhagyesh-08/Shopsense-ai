package com.aicommerceassistant.dto.price;

import java.math.BigDecimal;
import java.util.List;

public record PriceTrendResponse(
        String productId,
        String productTitle,
        BigDecimal currentPrice,
        BigDecimal lowestPrice,
        BigDecimal highestPrice,
        BigDecimal averagePrice,
        BigDecimal priceChangeAmount,
        BigDecimal priceChangePercent,
        List<PricePointResponse> history
) {
}