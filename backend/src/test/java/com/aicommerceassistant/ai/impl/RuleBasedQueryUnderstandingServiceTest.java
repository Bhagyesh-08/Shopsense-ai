package com.aicommerceassistant.ai.impl;

import com.aicommerceassistant.dto.ai.QueryUnderstandingResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RuleBasedQueryUnderstandingServiceTest {

    private final RuleBasedQueryUnderstandingService service = new RuleBasedQueryUnderstandingService();

    @Test
    void understandsBudgetCategoryAndUsageIntent() {
        QueryUnderstandingResponse response = service.understand("I need a white running shoes under ₹5000 for daily jogging");

        assertEquals("shoes", response.category());
        assertEquals(5000, response.maxBudget().intValue());
        assertTrue(response.colors().contains("white"));
        assertTrue(response.usageHints().contains("jogging"));
        assertEquals("budget_search", response.intent());
    }
}
