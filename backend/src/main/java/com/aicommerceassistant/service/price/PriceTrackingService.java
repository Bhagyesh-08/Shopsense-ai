package com.aicommerceassistant.service.price;

import com.aicommerceassistant.dto.price.PriceRecordRequest;
import com.aicommerceassistant.dto.price.PriceTrendResponse;

public interface PriceTrackingService {

    void recordPrice(PriceRecordRequest request);

    PriceTrendResponse getTrend(String productId);
}