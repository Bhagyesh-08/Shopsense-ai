package com.aicommerceassistant.dto.product;

import java.util.List;

public record ProductMatchGroupResponse(
        String canonicalKey,
        ProductResponse canonicalProduct,
        List<ProductResponse> variants,
        double similarityScore
) {
}
