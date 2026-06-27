package com.aicommerceassistant.service.price.impl;

import com.aicommerceassistant.dto.price.PricePointResponse;
import com.aicommerceassistant.dto.price.PriceRecordRequest;
import com.aicommerceassistant.dto.price.PriceTrendResponse;
import com.aicommerceassistant.entity.PriceHistory;
import com.aicommerceassistant.repository.PriceHistoryRepository;
import com.aicommerceassistant.service.price.PriceTrackingService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class JpaPriceTrackingService implements PriceTrackingService {

    private final PriceHistoryRepository priceHistoryRepository;

    public JpaPriceTrackingService(PriceHistoryRepository priceHistoryRepository) {
        this.priceHistoryRepository = priceHistoryRepository;
    }

    @Override
    public void recordPrice(PriceRecordRequest request) {
        PriceHistory entry = new PriceHistory();
        entry.setProductId(request.productId());
        entry.setProductTitle(request.productTitle().trim());
        entry.setStore(request.store().trim());
        entry.setPrice(request.price().setScale(2, RoundingMode.HALF_UP));
        entry.setRecordedAt(Instant.now());
        priceHistoryRepository.save(entry);
    }

    @Override
    @Transactional(readOnly = true)
    public PriceTrendResponse getTrend(String productId) {
        List<PriceHistory> history = priceHistoryRepository.findByProductIdOrderByRecordedAtAsc(productId);
        if (history.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No price history found for product: " + productId);
        }

        BigDecimal lowest = history.stream().map(PriceHistory::getPrice).min(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        BigDecimal highest = history.stream().map(PriceHistory::getPrice).max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        BigDecimal average = history.stream()
                .map(PriceHistory::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(history.size()), 2, RoundingMode.HALF_UP);

        PriceHistory latest = history.get(history.size() - 1);
        BigDecimal currentPrice = latest.getPrice();
        BigDecimal firstPrice = history.get(0).getPrice();
        BigDecimal priceChangeAmount = currentPrice.subtract(firstPrice).setScale(2, RoundingMode.HALF_UP);
        BigDecimal priceChangePercent = firstPrice.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : priceChangeAmount.divide(firstPrice, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)).setScale(2, RoundingMode.HALF_UP);

        List<PricePointResponse> points = history.stream()
                .map(entry -> new PricePointResponse(entry.getRecordedAt(), entry.getPrice(), entry.getStore()))
                .toList();

        return new PriceTrendResponse(
                latest.getProductId(),
                latest.getProductTitle(),
                currentPrice,
                lowest,
                highest,
                average,
                priceChangeAmount,
                priceChangePercent,
                points);
    }
}