package com.duong.fishing.auth.dto;

/**
 * Public auth response body. Contains only the access token: the refresh token
 * is delivered separately via an HttpOnly cookie, and the user is not included.
 */
public record AuthResponse(String accessToken) {
}
