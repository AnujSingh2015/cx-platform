package com.facient.cx.user.model.response;

public record JwtResponse(String accessToken, String refreshToken, String message) {
}
