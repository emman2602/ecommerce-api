package com.aledul.ecommerce_api.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponseDTO(
        String message,
        String error,
        int status,
        LocalDateTime timestamp
) {}
