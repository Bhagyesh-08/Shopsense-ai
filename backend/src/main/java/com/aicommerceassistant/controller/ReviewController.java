package com.aicommerceassistant.controller;

import com.aicommerceassistant.ai.ReviewSummarizationService;
import com.aicommerceassistant.dto.review.ReviewSummarizationRequest;
import com.aicommerceassistant.dto.review.ReviewSummaryResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {

    private final ReviewSummarizationService reviewSummarizationService;

    public ReviewController(ReviewSummarizationService reviewSummarizationService) {
        this.reviewSummarizationService = reviewSummarizationService;
    }

    @PostMapping("/summarize")
    public ReviewSummaryResponse summarize(@Valid @RequestBody ReviewSummarizationRequest request) {
        return reviewSummarizationService.summarize(request);
    }
}