package com.marketpulse.auth_service.service;

import com.marketpulse.auth_service.dto.AuthResponse;
import com.marketpulse.auth_service.dto.LoginRequest;
import com.marketpulse.auth_service.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest req);
    AuthResponse login(LoginRequest req);
    void deleteUser(String username);
}
