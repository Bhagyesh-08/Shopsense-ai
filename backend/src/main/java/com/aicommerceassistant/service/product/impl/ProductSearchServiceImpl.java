package com.aicommerceassistant.service.product.impl;

import com.aicommerceassistant.adapter.product.ProductSourceAdapter;
import com.aicommerceassistant.adapter.product.VendorProductRecord;
import com.aicommerceassistant.dto.product.ProductResponse;
import com.aicommerceassistant.dto.product.ProductSearchRequest;
import com.aicommerceassistant.dto.product.ProductSearchResponse;
import com.aicommerceassistant.service.product.ProductMatchingService;
import com.aicommerceassistant.service.product.ProductNormalizationService;
import com.aicommerceassistant.service.product.ProductSearchService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

@Service
public class ProductSearchServiceImpl implements ProductSearchService {

    private final List<ProductSourceAdapter<? extends VendorProductRecord>> productSourceAdapters;
    private final ProductNormalizationService normalizationService;
    private final ProductMatchingService productMatchingService;

    public ProductSearchServiceImpl(List<ProductSourceAdapter<? extends VendorProductRecord>> productSourceAdapters,
                                    ProductNormalizationService normalizationService,
                                    ProductMatchingService productMatchingService) {
        this.productSourceAdapters = productSourceAdapters;
        this.normalizationService = normalizationService;
        this.productMatchingService = productMatchingService;
    }

    @Override
    public ProductSearchResponse search(ProductSearchRequest request) {
        String query = request.query() == null ? "" : request.query().trim();
        String category = request.category() == null ? "" : request.category().trim().toLowerCase(Locale.ROOT);
        Integer maxPrice = request.maxPrice();

        List<ProductResponse> results = new ArrayList<>();
        for (ProductSourceAdapter<? extends VendorProductRecord> adapter : productSourceAdapters) {
            for (VendorProductRecord record : adapter.fetchProducts()) {
                if (!matchesQuery(record, query)) {
                    continue;
                }
                if (!matchesCategory(record, category)) {
                    continue;
                }
                if (!matchesBudget(record, maxPrice)) {
                    continue;
                }
                results.add(normalizationService.normalize(record));
            }
        }

        List<com.aicommerceassistant.dto.product.ProductMatchGroupResponse> groups = productMatchingService.groupSimilarProducts(results);

        return new ProductSearchResponse(query, results.size(), groups.size(), groups);
    }

    private boolean matchesQuery(VendorProductRecord record, String query) {
        if (query.isBlank()) {
            return true;
        }

        String haystack = (record.title() + " " + record.description() + " " + String.join(" ", record.features()))
                .toLowerCase(Locale.ROOT);
        for (String token : query.toLowerCase(Locale.ROOT).split("\\s+")) {
            if (!token.isBlank() && !haystack.contains(token)) {
                return false;
            }
        }
        return true;
    }

    private boolean matchesCategory(VendorProductRecord record, String category) {
        return category.isBlank() || record.category().toLowerCase(Locale.ROOT).contains(category);
    }

    private boolean matchesBudget(VendorProductRecord record, Integer maxPrice) {
        return maxPrice == null || Objects.isNull(record.price()) || record.price().intValue() <= maxPrice;
    }
}