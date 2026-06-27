package com.aicommerceassistant.dto.activity;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record SearchHistoryRecordRequest(
        @NotBlank String queryText,
        String category,
        Double maxBudget,
        @Min(0) @Max(1000) Integer resultCount
) {
}