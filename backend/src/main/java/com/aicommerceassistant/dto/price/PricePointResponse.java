package com.aicommerceassistant.dto.price;

import java.math.BigDecimal;
import java.time.Instant;

public record PricePointResponse(Instant recordedAt, BigDecimal price, String store) {
}