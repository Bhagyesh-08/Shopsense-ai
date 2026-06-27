package com.aicommerceassistant.service;

import com.aicommerceassistant.dto.auth.AuthResponse;
import com.aicommerceassistant.dto.auth.LoginRequest;
import com.aicommerceassistant.dto.auth.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
