package com.aicommerceassistant.service.activity;

import com.aicommerceassistant.dto.activity.SearchHistoryRecordRequest;
import com.aicommerceassistant.dto.activity.SearchHistoryItemResponse;
import com.aicommerceassistant.security.UserPrincipal;

import java.util.List;

public interface SearchHistoryService {

    void recordSearch(UserPrincipal principal, SearchHistoryRecordRequest request);

    List<SearchHistoryItemResponse> getRecentSearches(UserPrincipal principal);
}