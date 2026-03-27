package com.actboo.auth.service;
import com.actboo.auth.dto.*;

public interface AuthService {
    LoginResponse login(LoginRequest req);
    void register(RegisterRequest req);
    void logout(String token);
    LoginResponse refreshToken(String refreshToken);
}
