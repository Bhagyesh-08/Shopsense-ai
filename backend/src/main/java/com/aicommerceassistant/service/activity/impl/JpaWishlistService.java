package com.aicommerceassistant.service.activity.impl;

import com.aicommerceassistant.dto.activity.WishlistItemResponse;
import com.aicommerceassistant.dto.activity.WishlistSaveRequest;
import com.aicommerceassistant.entity.WishlistItem;
import com.aicommerceassistant.repository.WishlistRepository;
import com.aicommerceassistant.security.UserPrincipal;
import com.aicommerceassistant.service.activity.WishlistService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class JpaWishlistService implements WishlistService {

    private final WishlistRepository wishlistRepository;

    public JpaWishlistService(WishlistRepository wishlistRepository) {
        this.wishlistRepository = wishlistRepository;
    }

    @Override
    public WishlistItemResponse addItem(UserPrincipal principal, WishlistSaveRequest request) {
        WishlistItem existing = wishlistRepository.findByUserIdAndProductId(principal.getId(), request.productId()).orElse(null);
        if (existing != null) {
            return toResponse(existing);
        }

        WishlistItem item = new WishlistItem();
        item.setUserId(principal.getId());
        item.setProductId(request.productId().trim());
        item.setProductTitle(request.productTitle().trim());
        item.setStore(request.store().trim());
        item.setCreatedAt(Instant.now());
        return toResponse(wishlistRepository.save(item));
    }

    @Override
    public void removeItem(UserPrincipal principal, String productId) {
        WishlistItem item = wishlistRepository.findByUserIdAndProductId(principal.getId(), productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Wishlist item not found"));
        wishlistRepository.delete(item);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WishlistItemResponse> getItems(UserPrincipal principal) {
        return wishlistRepository.findByUserIdOrderByCreatedAtDesc(principal.getId()).stream()
                .map(this::toResponse)
                .toList();
    }

    private WishlistItemResponse toResponse(WishlistItem item) {
        return new WishlistItemResponse(
                item.getId(),
                item.getProductId(),
                item.getProductTitle(),
                item.getStore(),
                item.getCreatedAt());
    }
}