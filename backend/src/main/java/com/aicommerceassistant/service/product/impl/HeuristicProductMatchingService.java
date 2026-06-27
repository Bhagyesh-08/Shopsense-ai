package com.aicommerceassistant.service.product.impl;

import com.aicommerceassistant.dto.product.ProductMatchGroupResponse;
import com.aicommerceassistant.dto.product.ProductResponse;
import com.aicommerceassistant.service.product.ProductMatchingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class HeuristicProductMatchingService implements ProductMatchingService {

    private static final double MATCH_THRESHOLD = 0.72;

    @Override
    public List<ProductMatchGroupResponse> groupSimilarProducts(List<ProductResponse> products) {
        List<ProductResponse> orderedProducts = new ArrayList<>(products);
        orderedProducts.sort(Comparator.comparing(ProductResponse::rating, Comparator.nullsLast(Comparator.reverseOrder()))
                .thenComparing(ProductResponse::reviewCount, Comparator.nullsLast(Comparator.reverseOrder())));

        List<ProductGroup> groups = new ArrayList<>();
        for (ProductResponse product : orderedProducts) {
            boolean assigned = false;
            for (ProductGroup group : groups) {
                double score = similarity(group.canonicalProduct(), product);
                if (score >= MATCH_THRESHOLD) {
                    group.addVariant(product, score);
                    assigned = true;
                    break;
                }
            }
            if (!assigned) {
                groups.add(new ProductGroup(product));
            }
        }

        return groups.stream()
                .map(ProductGroup::toResponse)
                .toList();
    }

    private double similarity(ProductResponse left, ProductResponse right) {
        Set<String> leftTokens = tokens(left);
        Set<String> rightTokens = tokens(right);

        if (leftTokens.isEmpty() || rightTokens.isEmpty()) {
            return 0.0;
        }

        Set<String> intersection = new HashSet<>(leftTokens);
        intersection.retainAll(rightTokens);

        Set<String> union = new HashSet<>(leftTokens);
        union.addAll(rightTokens);

        double titleScore = (double) intersection.size() / union.size();
        double categoryScore = safeEquals(left.category(), right.category()) ? 0.18 : 0.0;
        double storePenalty = safeEquals(left.store(), right.store()) ? 0.0 : 0.04;
        double ratingAffinity = ratingAffinity(left.rating(), right.rating());

        return Math.min(titleScore * 0.62 + categoryScore + ratingAffinity - storePenalty, 1.0);
    }

    private Set<String> tokens(ProductResponse product) {
        StringBuilder builder = new StringBuilder();
        builder.append(nullToEmpty(product.title())).append(' ')
                .append(nullToEmpty(product.category())).append(' ')
                .append(nullToEmpty(product.description())).append(' ')
                .append(String.join(" ", nullSafeList(product.features()))).append(' ')
                .append(String.join(" ", nullSafeList(product.specifications())));

        String sanitized = builder.toString()
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9 ]", " ")
                .replaceAll("\\b\\d+[a-z]*\\b", " ");

        Set<String> tokens = new LinkedHashSet<>();
        for (String token : sanitized.split("\\s+")) {
            if (token.length() < 3 || isStopWord(token)) {
                continue;
            }
            tokens.add(normalizeToken(token));
        }
        return tokens;
    }

    private boolean isStopWord(String token) {
        return Set.of(
                "for", "the", "and", "with", "under", "below", "best", "good", "daily",
                "up", "to", "from", "model", "series", "new", "sale", "pack", "set"
        ).contains(token);
    }

    private String normalizeToken(String token) {
        if (token.endsWith("s") && token.length() > 4) {
            return token.substring(0, token.length() - 1);
        }
        return token;
    }

    private boolean safeEquals(String left, String right) {
        if (left == null || right == null) {
            return false;
        }
        return left.equalsIgnoreCase(right);
    }

    private double ratingAffinity(Double leftRating, Double rightRating) {
        if (leftRating == null || rightRating == null) {
            return 0.0;
        }
        double distance = Math.abs(leftRating - rightRating);
        return Math.max(0.0, 0.1 - distance * 0.03);
    }

    private static String nullToEmpty(String value) {
        return value == null ? "" : value;
    }

    private List<String> nullSafeList(List<String> values) {
        return values == null ? List.of() : values;
    }

    private static final class ProductGroup {
        private final ProductResponse canonicalProduct;
        private final List<ProductResponse> variants = new ArrayList<>();
        private double bestSimilarity = 1.0;

        private ProductGroup(ProductResponse canonicalProduct) {
            this.canonicalProduct = canonicalProduct;
            this.variants.add(canonicalProduct);
        }

        private ProductResponse canonicalProduct() {
            return canonicalProduct;
        }

        private void addVariant(ProductResponse product, double similarity) {
            variants.add(product);
            bestSimilarity = Math.max(bestSimilarity, similarity);
        }

        private ProductMatchGroupResponse toResponse() {
            return new ProductMatchGroupResponse(
                    canonicalKey(canonicalProduct),
                    canonicalProduct,
                    List.copyOf(variants),
                    round(bestSimilarity));
        }

        private String canonicalKey(ProductResponse product) {
            return (nullToEmpty(product.category()) + ":" + nullToEmpty(product.title())).toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-");
        }

        private double round(double value) {
            return Math.round(value * 100.0) / 100.0;
        }
    }
}
