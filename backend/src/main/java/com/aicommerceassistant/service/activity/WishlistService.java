package com.aicommerceassistant.service.activity;

import com.aicommerceassistant.dto.activity.WishlistItemResponse;
import com.aicommerceassistant.dto.activity.WishlistSaveRequest;
import com.aicommerceassistant.security.UserPrincipal;

import java.util.List;

public interface WishlistService {

    WishlistItemResponse addItem(UserPrincipal principal, WishlistSaveRequest request);

    void removeItem(UserPrincipal principal, String productId);

    List<WishlistItemResponse> getItems(UserPrincipal principal);
}