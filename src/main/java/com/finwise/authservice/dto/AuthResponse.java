package com.finwise.authservice.dto;

public record AuthResponse(
        String accessToken,
        String tokenType
) {}
