package com.aicommerceassistant.service.activity.impl;

import com.aicommerceassistant.dto.activity.SearchHistoryItemResponse;
import com.aicommerceassistant.dto.activity.UserDashboardResponse;
import com.aicommerceassistant.dto.activity.WishlistItemResponse;
import com.aicommerceassistant.repository.SearchHistoryRepository;
import com.aicommerceassistant.repository.WishlistRepository;
import com.aicommerceassistant.security.UserPrincipal;
import com.aicommerceassistant.service.activity.DashboardService;
import com.aicommerceassistant.service.activity.SearchHistoryService;
import com.aicommerceassistant.service.activity.WishlistService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDashboardService implements DashboardService {

    private final SearchHistoryRepository searchHistoryRepository;
    private final WishlistRepository wishlistRepository;
    private final SearchHistoryService searchHistoryService;
    private final WishlistService wishlistService;

    public UserDashboardService(SearchHistoryRepository searchHistoryRepository,
                                WishlistRepository wishlistRepository,
                                SearchHistoryService searchHistoryService,
                                WishlistService wishlistService) {
        this.searchHistoryRepository = searchHistoryRepository;
        this.wishlistRepository = wishlistRepository;
        this.searchHistoryService = searchHistoryService;
        this.wishlistService = wishlistService;
    }

    @Override
    public UserDashboardResponse getDashboard(UserPrincipal principal) {
        List<SearchHistoryItemResponse> searches = searchHistoryService.getRecentSearches(principal);
        List<WishlistItemResponse> wishlistItems = wishlistService.getItems(principal);
        return new UserDashboardResponse(
                principal.getFullName(),
                searchHistoryRepository.countByUserId(principal.getId()),
                wishlistRepository.countByUserId(principal.getId()),
                searches,
                wishlistItems,
                buildInsight(searches, wishlistItems));
    }

    private String buildInsight(List<SearchHistoryItemResponse> searches, List<WishlistItemResponse> wishlistItems) {
        if (!wishlistItems.isEmpty()) {
            return "User has active saved items, which is a good signal for price alerts and comparison features.";
        }
        if (!searches.isEmpty()) {
            return "User is actively searching, but no wishlist items have been saved yet.";
        }
        return "No activity yet. The next best action is to surface popular recommendations.";
    }
}