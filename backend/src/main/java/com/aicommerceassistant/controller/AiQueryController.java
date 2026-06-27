package com.aicommerceassistant.controller;

import com.aicommerceassistant.ai.QueryUnderstandingService;
import com.aicommerceassistant.dto.ai.QueryUnderstandingRequest;
import com.aicommerceassistant.dto.ai.QueryUnderstandingResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ai/query")
public class AiQueryController {

    private final QueryUnderstandingService queryUnderstandingService;

    public AiQueryController(QueryUnderstandingService queryUnderstandingService) {
        this.queryUnderstandingService = queryUnderstandingService;
    }

    @PostMapping("/understand")
    public QueryUnderstandingResponse understand(@Valid @RequestBody QueryUnderstandingRequest request) {
        return queryUnderstandingService.understand(request.query());
    }
}