package com.aicommerceassistant.service.product.impl;

import com.aicommerceassistant.adapter.product.VendorProductRecord;
import com.aicommerceassistant.dto.product.ProductResponse;
import com.aicommerceassistant.service.product.ProductNormalizationService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Service
public class ProductNormalizationServiceImpl implements ProductNormalizationService {

    @Override
    public ProductResponse normalize(VendorProductRecord record) {
        BigDecimal discountPercent = calculateDiscount(record.price(), record.originalPrice());
        return new ProductResponse(
                UUID.nameUUIDFromBytes((record.store() + ":" + record.sku()).getBytes(StandardCharsets.UTF_8)),
                record.title(),
                record.price(),
                record.originalPrice(),
                record.rating(),
                record.reviewCount(),
                record.imageUrl(),
                record.deliveryDays(),
                record.store(),
                record.category(),
                record.description(),
                record.features(),
                record.specifications(),
                record.productUrl(),
                record.available(),
                discountPercent);
    }

    private BigDecimal calculateDiscount(BigDecimal price, BigDecimal originalPrice) {
        if (price == null || originalPrice == null || originalPrice.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        if (price.compareTo(originalPrice) >= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal discount = originalPrice.subtract(price)
                .divide(originalPrice, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
        return discount.setScale(2, RoundingMode.HALF_UP);
    }
}