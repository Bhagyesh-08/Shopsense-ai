package com.aicommerceassistant.service.product;

import com.aicommerceassistant.dto.product.ProductSearchRequest;
import com.aicommerceassistant.dto.product.ProductSearchResponse;

public interface ProductSearchService {

    ProductSearchResponse search(ProductSearchRequest request);
}