package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.AuthResponse;
import com.mohamedbakaryyattoura.backend_ticketing.dto.LoginRequest;
import com.mohamedbakaryyattoura.backend_ticketing.dto.RegisterRequest;

public interface AuthService {
    AuthResponse login(LoginRequest loginRequest);

    AuthResponse register(RegisterRequest registerRequest);

}
