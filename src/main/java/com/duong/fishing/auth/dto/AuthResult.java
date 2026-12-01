package com.duong.fishing.auth.dto;

/**
 * Internal result of the auth service. Holds both tokens so the controller can
 * put the refresh token into an HttpOnly cookie and the access token into the
 * response body.
 */
public record AuthResult(String accessToken, String refreshToken) {
}
