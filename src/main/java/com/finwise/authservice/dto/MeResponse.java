package com.finwise.authservice.dto;

import java.util.UUID;

public record MeResponse(
        UUID id,
        String email,
        String fullName
) {}
