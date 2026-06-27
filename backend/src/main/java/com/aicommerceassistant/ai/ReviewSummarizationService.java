package com.aicommerceassistant.ai;

import com.aicommerceassistant.dto.review.ReviewSummarizationRequest;
import com.aicommerceassistant.dto.review.ReviewSummaryResponse;

public interface ReviewSummarizationService {

    ReviewSummaryResponse summarize(ReviewSummarizationRequest request);
}