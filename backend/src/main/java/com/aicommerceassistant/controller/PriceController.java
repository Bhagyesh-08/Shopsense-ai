package com.aicommerceassistant.controller;

import com.aicommerceassistant.dto.price.PriceRecordRequest;
import com.aicommerceassistant.dto.price.PriceTrendResponse;
import com.aicommerceassistant.service.price.PriceTrackingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/prices")
public class PriceController {

    private final PriceTrackingService priceTrackingService;

    public PriceController(PriceTrackingService priceTrackingService) {
        this.priceTrackingService = priceTrackingService;
    }

    @PostMapping("/track")
    @ResponseStatus(HttpStatus.CREATED)
    public void record(@Valid @RequestBody PriceRecordRequest request) {
        priceTrackingService.recordPrice(request);
    }

    @GetMapping("/{productId}/trend")
    public PriceTrendResponse trend(@PathVariable String productId) {
        return priceTrackingService.getTrend(productId);
    }
}