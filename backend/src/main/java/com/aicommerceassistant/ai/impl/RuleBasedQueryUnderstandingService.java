package com.aicommerceassistant.ai.impl;

import com.aicommerceassistant.ai.QueryUnderstandingService;
import com.aicommerceassistant.dto.ai.QueryUnderstandingResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class RuleBasedQueryUnderstandingService implements QueryUnderstandingService {

    private static final Pattern RANGE_PATTERN = Pattern.compile("(?:between|from)\\s+₹?([0-9]+(?:\\.[0-9]+)?)\\s+(?:and|to)\\s+₹?([0-9]+(?:\\.[0-9]+)?)", Pattern.CASE_INSENSITIVE);
    private static final Pattern UNDER_PATTERN = Pattern.compile("(?:under|below|less than|upto|up to)\\s+₹?([0-9]+(?:\\.[0-9]+)?)", Pattern.CASE_INSENSITIVE);
    private static final Pattern BRAND_PATTERN = Pattern.compile("\\b(HP|Dell|Lenovo|Acer|Asus|Apple|Samsung|Sony|JBL|Boat|boAt|Nike|Adidas|Puma|OnePlus|Xiaomi|Redmi|Realme|Nothing|Canon|Nikon|Sony)\\b", Pattern.CASE_INSENSITIVE);

    private static final Map<String, List<String>> CATEGORY_KEYWORDS = Map.of(
            "laptop", List.of("laptop", "notebook", "ultrabook"),
            "headphones", List.of("headphone", "headphones", "earbuds", "earphone", "earphones"),
            "shoes", List.of("shoe", "shoes", "sneakers", "running shoes"),
            "backpack", List.of("backpack", "bag", "rucksack"),
            "monitor", List.of("monitor", "display", "screen"),
            "phone", List.of("phone", "smartphone", "mobile")
    );

    private static final Map<String, List<String>> USAGE_KEYWORDS = Map.of(
            "gaming", List.of("gaming", "game", "fps", "gamer"),
            "college", List.of("college", "campus", "study", "student"),
            "programming", List.of("programming", "coding", "developer", "dev"),
            "jogging", List.of("jogging", "running", "run", "workout", "fitness"),
            "office", List.of("office", "work", "productivity", "business")
    );

    private static final Map<String, List<String>> COLOR_KEYWORDS = Map.ofEntries(
            Map.entry("black", List.of("black")),
            Map.entry("white", List.of("white")),
            Map.entry("blue", List.of("blue")),
            Map.entry("red", List.of("red")),
            Map.entry("green", List.of("green")),
            Map.entry("grey", List.of("grey", "gray")),
            Map.entry("silver", List.of("silver")),
            Map.entry("pink", List.of("pink")),
            Map.entry("brown", List.of("brown"))
    );

    @Override
    public QueryUnderstandingResponse understand(String query) {
        String originalQuery = query == null ? "" : query.trim();
        String normalizedQuery = originalQuery.toLowerCase(Locale.ROOT);

        String category = detectCategory(normalizedQuery);
        BigDecimal[] budget = detectBudget(normalizedQuery);
        List<String> brands = detectMatches(originalQuery, BRAND_PATTERN);
        List<String> colors = detectKeywords(normalizedQuery, COLOR_KEYWORDS);
        List<String> usageHints = detectKeywords(normalizedQuery, USAGE_KEYWORDS);
        List<String> keywords = extractKeywords(normalizedQuery);
        String intent = inferIntent(normalizedQuery);
        double confidence = calculateConfidence(category, budget, colors, usageHints, brands);

        return new QueryUnderstandingResponse(
                originalQuery,
                normalizedQuery,
                category,
                budget[0],
                budget[1],
                brands,
                colors,
                usageHints,
                keywords,
                intent,
                confidence,
                buildExplanation(category, budget, brands, colors, usageHints, intent));
    }

    private String detectCategory(String normalizedQuery) {
        for (Map.Entry<String, List<String>> entry : CATEGORY_KEYWORDS.entrySet()) {
            for (String keyword : entry.getValue()) {
                if (normalizedQuery.contains(keyword)) {
                    return entry.getKey();
                }
            }
        }
        return "unknown";
    }

    private BigDecimal[] detectBudget(String normalizedQuery) {
        Matcher rangeMatcher = RANGE_PATTERN.matcher(normalizedQuery);
        if (rangeMatcher.find()) {
            return new BigDecimal[] {
                    new BigDecimal(rangeMatcher.group(1)),
                    new BigDecimal(rangeMatcher.group(2))
            };
        }

        Matcher underMatcher = UNDER_PATTERN.matcher(normalizedQuery);
        if (underMatcher.find()) {
            BigDecimal maxBudget = new BigDecimal(underMatcher.group(1));
            return new BigDecimal[] { BigDecimal.ZERO, maxBudget };
        }

        return new BigDecimal[] { null, null };
    }

    private List<String> detectMatches(String source, Pattern pattern) {
        Matcher matcher = pattern.matcher(source);
        List<String> matches = new ArrayList<>();
        while (matcher.find()) {
            matches.add(normalizeLabel(matcher.group()));
        }
        return distinctPreserveOrder(matches);
    }

    private List<String> detectKeywords(String normalizedQuery, Map<String, List<String>> keywordMap) {
        List<String> matches = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : keywordMap.entrySet()) {
            for (String keyword : entry.getValue()) {
                if (normalizedQuery.contains(keyword)) {
                    matches.add(entry.getKey());
                    break;
                }
            }
        }
        return distinctPreserveOrder(matches);
    }

    private List<String> extractKeywords(String normalizedQuery) {
        String sanitized = normalizedQuery.replaceAll("[₹,./]", " ");
        String[] tokens = sanitized.split("\\s+");
        List<String> keywords = new ArrayList<>();
        for (String token : tokens) {
            if (token.isBlank()) {
                continue;
            }
            if (token.matches("[0-9]+")) {
                continue;
            }
            if (token.length() < 3) {
                continue;
            }
            if (isStopWord(token)) {
                continue;
            }
            keywords.add(token);
        }
        return distinctPreserveOrder(keywords);
    }

    private boolean isStopWord(String token) {
        return List.of("i", "need", "want", "show", "me", "for", "the", "a", "an", "best", "under", "below", "with", "and", "to", "of", "in", "daily").contains(token);
    }

    private String inferIntent(String normalizedQuery) {
        if (normalizedQuery.contains("best") || normalizedQuery.contains("recommend")) {
            return "recommendation";
        }
        if (normalizedQuery.contains("compare")) {
            return "comparison";
        }
        if (normalizedQuery.contains("under") || normalizedQuery.contains("below") || normalizedQuery.contains("budget")) {
            return "budget_search";
        }
        return "search";
    }

    private double calculateConfidence(String category, BigDecimal[] budget, List<String> colors, List<String> usageHints, List<String> brands) {
        double score = 0.2;
        if (!"unknown".equals(category)) {
            score += 0.3;
        }
        if (budget[1] != null) {
            score += 0.2;
        }
        if (!colors.isEmpty()) {
            score += 0.1;
        }
        if (!usageHints.isEmpty()) {
            score += 0.1;
        }
        if (!brands.isEmpty()) {
            score += 0.1;
        }
        return Math.min(score, 0.99);
    }

    private String buildExplanation(String category,
                                    BigDecimal[] budget,
                                    List<String> brands,
                                    List<String> colors,
                                    List<String> usageHints,
                                    String intent) {
        List<String> parts = new ArrayList<>();
        parts.add("Intent detected as " + intent.replace('_', ' '));
        if (!"unknown".equals(category)) {
            parts.add("category=" + category);
        }
        if (budget[1] != null) {
            parts.add("budget up to ₹" + budget[1].toPlainString());
        }
        if (!colors.isEmpty()) {
            parts.add("colors=" + String.join(", ", colors));
        }
        if (!usageHints.isEmpty()) {
            parts.add("usage=" + String.join(", ", usageHints));
        }
        if (!brands.isEmpty()) {
            parts.add("brands=" + String.join(", ", brands));
        }
        return String.join("; ", parts);
    }

    private List<String> distinctPreserveOrder(List<String> values) {
        return values.stream().distinct().toList();
    }

    private String normalizeLabel(String value) {
        String lower = value.toLowerCase(Locale.ROOT);
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}