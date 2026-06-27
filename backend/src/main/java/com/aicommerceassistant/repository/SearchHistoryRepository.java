package com.aicommerceassistant.repository;

import com.aicommerceassistant.entity.SearchHistoryEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SearchHistoryRepository extends JpaRepository<SearchHistoryEntry, UUID> {

    List<SearchHistoryEntry> findTop10ByUserIdOrderByCreatedAtDesc(UUID userId);

    long countByUserId(UUID userId);
}