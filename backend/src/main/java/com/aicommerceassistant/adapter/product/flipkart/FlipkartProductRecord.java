package com.aicommerceassistant.adapter.product.flipkart;

import com.aicommerceassistant.adapter.product.VendorProductRecord;

import java.math.BigDecimal;
import java.util.List;

public record FlipkartProductRecord(
        String sku,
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
        boolean available
) implements VendorProductRecord {
}