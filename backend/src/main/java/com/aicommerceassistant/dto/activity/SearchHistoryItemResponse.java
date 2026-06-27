package com.aicommerceassistant.dto.activity;

import java.time.Instant;

public record SearchHistoryItemResponse(
        Instant createdAt,
        String queryText,
        String category,
        Double maxBudget,
        Integer resultCount
) {
}