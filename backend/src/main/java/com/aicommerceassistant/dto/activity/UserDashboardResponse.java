package com.aicommerceassistant.dto.activity;

import java.util.List;

public record UserDashboardResponse(
        String userName,
        long searchCount,
        long wishlistCount,
        List<SearchHistoryItemResponse> recentSearches,
        List<WishlistItemResponse> wishlistItems,
        String insight
) {
}