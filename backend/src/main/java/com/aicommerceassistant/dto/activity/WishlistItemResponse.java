package com.aicommerceassistant.dto.activity;

import java.time.Instant;
import java.util.UUID;

public record WishlistItemResponse(
        UUID id,
        String productId,
        String productTitle,
        String store,
        Instant createdAt
) {
}