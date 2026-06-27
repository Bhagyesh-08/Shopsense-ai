package com.aicommerceassistant.service.activity.impl;

import com.aicommerceassistant.dto.activity.SearchHistoryItemResponse;
import com.aicommerceassistant.dto.activity.SearchHistoryRecordRequest;
import com.aicommerceassistant.entity.SearchHistoryEntry;
import com.aicommerceassistant.repository.SearchHistoryRepository;
import com.aicommerceassistant.security.UserPrincipal;
import com.aicommerceassistant.service.activity.SearchHistoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class JpaSearchHistoryService implements SearchHistoryService {

    private final SearchHistoryRepository searchHistoryRepository;

    public JpaSearchHistoryService(SearchHistoryRepository searchHistoryRepository) {
        this.searchHistoryRepository = searchHistoryRepository;
    }

    @Override
    public void recordSearch(UserPrincipal principal, SearchHistoryRecordRequest request) {
        SearchHistoryEntry entry = new SearchHistoryEntry();
        entry.setUserId(principal.getId());
        entry.setQueryText(request.queryText().trim());
        entry.setCategory(request.category() == null ? null : request.category().trim());
        entry.setMaxBudget(request.maxBudget());
        entry.setResultCount(request.resultCount() == null ? 0 : request.resultCount());
        searchHistoryRepository.save(entry);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SearchHistoryItemResponse> getRecentSearches(UserPrincipal principal) {
        return searchHistoryRepository.findTop10ByUserIdOrderByCreatedAtDesc(principal.getId()).stream()
                .map(entry -> new SearchHistoryItemResponse(
                        entry.getCreatedAt(),
                        entry.getQueryText(),
                        entry.getCategory(),
                        entry.getMaxBudget(),
                        entry.getResultCount()))
                .toList();
    }
}