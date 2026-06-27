package com.aicommerceassistant.dto.product;

public record ProductSearchRequest(String query, String category, Integer maxPrice) {
}