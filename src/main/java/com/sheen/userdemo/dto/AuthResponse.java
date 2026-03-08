package com.sheen.userdemo.dto;

public record AuthResponse(
        String accessToken,
        String refreshToken
) {
}
