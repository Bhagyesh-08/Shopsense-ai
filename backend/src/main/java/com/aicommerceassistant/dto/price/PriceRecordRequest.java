package com.aicommerceassistant.dto.price;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PriceRecordRequest(
        @NotBlank String productId,
        @NotBlank String productTitle,
        @NotBlank String store,
        @NotNull BigDecimal price
) {
}