package com.aicommerceassistant.dto.ai;

import java.math.BigDecimal;
import java.util.List;

public record QueryUnderstandingResponse(
        String originalQuery,
        String normalizedQuery,
        String category,
        BigDecimal minBudget,
        BigDecimal maxBudget,
        List<String> brands,
        List<String> colors,
        List<String> usageHints,
        List<String> keywords,
        String intent,
        double confidence,
        String explanation
) {
}