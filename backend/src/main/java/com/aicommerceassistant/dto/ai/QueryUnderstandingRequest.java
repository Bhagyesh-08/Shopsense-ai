package com.aicommerceassistant.dto.ai;

import jakarta.validation.constraints.NotBlank;

public record QueryUnderstandingRequest(@NotBlank String query) {
}