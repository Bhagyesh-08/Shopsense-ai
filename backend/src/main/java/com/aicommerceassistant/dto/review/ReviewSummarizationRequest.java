package com.aicommerceassistant.dto.review;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record ReviewSummarizationRequest(
        @NotBlank String productId,
        @NotBlank String productTitle,
        @NotEmpty List<@NotBlank String> reviews
) {
}