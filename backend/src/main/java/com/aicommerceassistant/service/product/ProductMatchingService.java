package com.aicommerceassistant.service.product;

import com.aicommerceassistant.dto.product.ProductMatchGroupResponse;
import com.aicommerceassistant.dto.product.ProductResponse;

import java.util.List;

public interface ProductMatchingService {

    List<ProductMatchGroupResponse> groupSimilarProducts(List<ProductResponse> products);
}
