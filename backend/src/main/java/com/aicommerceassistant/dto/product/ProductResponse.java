package com.aicommerceassistant.dto.product;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String title,
        BigDecimal price,
        BigDecimal originalPrice,
        Double rating,
        Integer reviewCount,
        String imageUrl,
        Integer deliveryDays,
        String store,
        String category,
        String description,
        List<String> features,
        List<String> specifications,
        String productUrl,
        boolean available,
        BigDecimal discountPercent
) {
}