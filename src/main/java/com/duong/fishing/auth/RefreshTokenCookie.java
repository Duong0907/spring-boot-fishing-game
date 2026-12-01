package com.duong.fishing.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class RefreshTokenCookie {

    public static final String NAME = "refresh_token";

    private final boolean secure;
    private final String sameSite;
    private final String path;
    private final Duration maxAge;

    public RefreshTokenCookie(
            @Value("${jwt.refresh-cookie.secure}") boolean secure,
            @Value("${jwt.refresh-cookie.same-site}") String sameSite,
            @Value("${jwt.refresh-cookie.path}") String path,
            @Value("${jwt.refresh-expiration-ms}") long refreshExpirationMs) {
        this.secure = secure;
        this.sameSite = sameSite;
        this.path = path;
        this.maxAge = Duration.ofMillis(refreshExpirationMs);
    }

    public ResponseCookie create(String refreshToken) {
        return ResponseCookie.from(NAME, refreshToken)
                .httpOnly(true)
                .secure(secure)
                .sameSite(sameSite)
                .path(path)
                .maxAge(maxAge)
                .build();
    }

    public ResponseCookie clear() {
        return ResponseCookie.from(NAME, "")
                .httpOnly(true)
                .secure(secure)
                .sameSite(sameSite)
                .path(path)
                .maxAge(Duration.ZERO)
                .build();
    }
}
