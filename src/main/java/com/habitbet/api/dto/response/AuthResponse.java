package com.habitbet.api.dto.response;

public record AuthResponse(
        String token,
        Long userId,
        String email,
        String fullName,
        Integer gems
) {}
