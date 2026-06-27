package com.aicommerceassistant.repository;

import com.aicommerceassistant.entity.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PriceHistoryRepository extends JpaRepository<PriceHistory, UUID> {

    List<PriceHistory> findByProductIdOrderByRecordedAtAsc(String productId);

    List<PriceHistory> findByProductIdOrderByRecordedAtDesc(String productId);
}