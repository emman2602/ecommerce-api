package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.*;

public interface AuthService {
    AuthResponseDTO register(RegisterRequestDTO requestDTO);
    AuthResponseDTO login(LoginRequestDTO requestDTO);
}
