package com.aicommerceassistant.dto.activity;

import jakarta.validation.constraints.NotBlank;

public record WishlistSaveRequest(
        @NotBlank String productId,
        @NotBlank String productTitle,
        @NotBlank String store
) {
}