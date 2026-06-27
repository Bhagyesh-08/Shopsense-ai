package com.aicommerceassistant.dto.auth;

import java.util.UUID;

public record UserProfileResponse(
        UUID id,
        String fullName,
        String email,
        String role
) {
}
