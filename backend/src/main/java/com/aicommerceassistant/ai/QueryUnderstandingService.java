package com.aicommerceassistant.ai;

import com.aicommerceassistant.dto.ai.QueryUnderstandingResponse;

public interface QueryUnderstandingService {

    QueryUnderstandingResponse understand(String query);
}