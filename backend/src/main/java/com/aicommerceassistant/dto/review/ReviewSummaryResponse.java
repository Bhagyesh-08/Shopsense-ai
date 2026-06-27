package com.aicommerceassistant.dto.review;

import java.util.List;

public record ReviewSummaryResponse(
        String productId,
        String productTitle,
        List<String> pros,
        List<String> cons,
        List<String> commonComplaints,
        String overallOpinion,
        double sentimentScore,
        String summary
) {
}