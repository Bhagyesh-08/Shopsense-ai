package com.aicommerceassistant.service.product;

import com.aicommerceassistant.adapter.product.VendorProductRecord;
import com.aicommerceassistant.dto.product.ProductResponse;

public interface ProductNormalizationService {

    ProductResponse normalize(VendorProductRecord record);
}