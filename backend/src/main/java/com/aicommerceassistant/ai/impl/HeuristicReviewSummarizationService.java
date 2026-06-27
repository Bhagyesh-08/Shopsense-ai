package com.aicommerceassistant.ai.impl;

import com.aicommerceassistant.ai.ReviewSummarizationService;
import com.aicommerceassistant.dto.review.ReviewSummarizationRequest;
import com.aicommerceassistant.dto.review.ReviewSummaryResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

@Service
public class HeuristicReviewSummarizationService implements ReviewSummarizationService {

    private static final List<String> POSITIVE_KEYWORDS = List.of(
            "good", "great", "excellent", "amazing", "comfortable", "fast", "value", "durable", "lightweight", "recommend", "premium", "love", "nice", "best", "satisfied"
    );

    private static final List<String> NEGATIVE_KEYWORDS = List.of(
            "bad", "poor", "slow", "heavy", "issue", "problem", "broken", "cheap", "disappointed", "return", "noise", "noisy", "average", "fit", "complaint"
    );

    private static final List<String> COMPLAINT_KEYWORDS = List.of(
            "battery", "delivery", "durability", "size", "fit", "heating", "overheating", "quality", "refund", "service", "support", "screen", "sound", "stitching", "material"
    );

    @Override
    public ReviewSummaryResponse summarize(ReviewSummarizationRequest request) {
        List<String> reviewTexts = request.reviews();
        Set<String> pros = new LinkedHashSet<>();
        Set<String> cons = new LinkedHashSet<>();
        Set<String> complaints = new LinkedHashSet<>();

        int positiveHits = 0;
        int negativeHits = 0;

        for (String review : reviewTexts) {
            String normalized = review.toLowerCase(Locale.ROOT);

            if (containsAny(normalized, POSITIVE_KEYWORDS)) {
                positiveHits++;
                pros.add(extractTheme(normalized, POSITIVE_KEYWORDS, "Positive feedback"));
            }

            if (containsAny(normalized, NEGATIVE_KEYWORDS)) {
                negativeHits++;
                cons.add(extractTheme(normalized, NEGATIVE_KEYWORDS, "Negative feedback"));
            }

            if (containsAny(normalized, COMPLAINT_KEYWORDS)) {
                complaints.add(extractTheme(normalized, COMPLAINT_KEYWORDS, "recurring issue"));
            }
        }

        double sentimentScore = calculateSentimentScore(reviewTexts.size(), positiveHits, negativeHits);
        String overallOpinion = buildOverallOpinion(sentimentScore, pros, cons, complaints);
        String summary = buildSummary(request.productTitle(), pros, cons, complaints, sentimentScore);

        return new ReviewSummaryResponse(
                request.productId(),
                request.productTitle(),
                trimToSize(pros, 4),
                trimToSize(cons, 4),
                trimToSize(complaints, 4),
                overallOpinion,
                sentimentScore,
                summary);
    }

    private boolean containsAny(String text, List<String> keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    private String extractTheme(String review, List<String> keywords, String fallback) {
        for (String keyword : keywords) {
            if (review.contains(keyword)) {
                return humanize(keyword);
            }
        }
        return fallback;
    }

    private String humanize(String value) {
        String[] parts = value.split("\\s+");
        List<String> normalized = new ArrayList<>();
        for (String part : parts) {
            if (part.isBlank()) {
                continue;
            }
            normalized.add(Character.toUpperCase(part.charAt(0)) + part.substring(1));
        }
        return String.join(" ", normalized);
    }

    private double calculateSentimentScore(int totalReviews, int positiveHits, int negativeHits) {
        if (totalReviews <= 0) {
            return 0.5;
        }

        double balance = (double) (positiveHits - negativeHits) / totalReviews;
        double score = 0.5 + (balance * 0.5);
        return Math.max(0.0, Math.min(1.0, Math.round(score * 100.0) / 100.0));
    }

    private String buildOverallOpinion(double sentimentScore,
                                       Set<String> pros,
                                       Set<String> cons,
                                       Set<String> complaints) {
        if (sentimentScore >= 0.75) {
            return "Strongly positive review sentiment with consistent praise across buyers.";
        }
        if (sentimentScore >= 0.55) {
            return "Mostly positive with a few concerns worth checking before purchase.";
        }
        if (!cons.isEmpty() || !complaints.isEmpty()) {
            return "Mixed feedback with recurring concerns that should be reviewed carefully.";
        }
        return "Limited but balanced feedback, so confidence should be moderate.";
    }

    private String buildSummary(String productTitle,
                                Set<String> pros,
                                Set<String> cons,
                                Set<String> complaints,
                                double sentimentScore) {
        return "Summary for " + productTitle + ": positive themes include "
                + joinOrDefault(pros, "overall satisfaction")
                + "; concerns include "
                + joinOrDefault(cons, "few major complaints")
                + "; recurring complaints: "
                + joinOrDefault(complaints, "none prominent")
                + "; sentiment score="
                + sentimentScore;
    }

    private List<String> trimToSize(Set<String> values, int limit) {
        return values.stream().limit(limit).toList();
    }

    private String joinOrDefault(Set<String> values, String fallback) {
        if (values.isEmpty()) {
            return fallback;
        }
        return String.join(", ", values);
    }
}