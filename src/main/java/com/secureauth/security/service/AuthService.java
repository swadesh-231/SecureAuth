package com.secureauth.security.service;

import com.secureauth.dto.RegisterRequest;
import com.secureauth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse registerUser(RegisterRequest registerRequest);
}
