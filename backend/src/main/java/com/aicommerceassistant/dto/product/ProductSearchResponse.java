package com.aicommerceassistant.dto.product;

import java.util.List;

public record ProductSearchResponse(
	String query,
	int totalCandidates,
	int matchedGroups,
	List<ProductMatchGroupResponse> groups
) {
}