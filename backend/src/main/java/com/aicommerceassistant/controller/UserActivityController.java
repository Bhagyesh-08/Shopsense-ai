package com.aicommerceassistant.controller;

import com.aicommerceassistant.dto.activity.SearchHistoryRecordRequest;
import com.aicommerceassistant.dto.activity.UserDashboardResponse;
import com.aicommerceassistant.dto.activity.WishlistItemResponse;
import com.aicommerceassistant.dto.activity.WishlistSaveRequest;
import com.aicommerceassistant.security.UserPrincipal;
import com.aicommerceassistant.service.activity.DashboardService;
import com.aicommerceassistant.service.activity.SearchHistoryService;
import com.aicommerceassistant.service.activity.WishlistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users/me")
public class UserActivityController {

    private final SearchHistoryService searchHistoryService;
    private final WishlistService wishlistService;
    private final DashboardService dashboardService;

    public UserActivityController(SearchHistoryService searchHistoryService,
                                  WishlistService wishlistService,
                                  DashboardService dashboardService) {
        this.searchHistoryService = searchHistoryService;
        this.wishlistService = wishlistService;
        this.dashboardService = dashboardService;
    }

    @PostMapping("/search-history")
    @ResponseStatus(HttpStatus.CREATED)
    public void recordSearch(@AuthenticationPrincipal UserPrincipal principal,
                             @Valid @RequestBody SearchHistoryRecordRequest request) {
        searchHistoryService.recordSearch(principal, request);
    }

    @GetMapping("/search-history")
    public List<?> recentSearches(@AuthenticationPrincipal UserPrincipal principal) {
        return searchHistoryService.getRecentSearches(principal);
    }

    @PostMapping("/wishlist")
    public ResponseEntity<WishlistItemResponse> addWishlistItem(@AuthenticationPrincipal UserPrincipal principal,
                                                                @Valid @RequestBody WishlistSaveRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(wishlistService.addItem(principal, request));
    }

    @GetMapping("/wishlist")
    public List<WishlistItemResponse> wishlist(@AuthenticationPrincipal UserPrincipal principal) {
        return wishlistService.getItems(principal);
    }

    @DeleteMapping("/wishlist/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeWishlistItem(@AuthenticationPrincipal UserPrincipal principal,
                                   @PathVariable String productId) {
        wishlistService.removeItem(principal, productId);
    }

    @GetMapping("/dashboard")
    public UserDashboardResponse dashboard(@AuthenticationPrincipal UserPrincipal principal) {
        return dashboardService.getDashboard(principal);
    }
}