package com.duong.fishing.auth;

import com.duong.fishing.auth.dto.AuthResult;
import com.duong.fishing.auth.dto.LoginRequest;
import com.duong.fishing.auth.dto.RegisterRequest;
import com.duong.fishing.shared.exception.ApiException;
import com.duong.fishing.shared.security.JwtService;
import com.duong.fishing.user.Role;
import com.duong.fishing.user.User;
import com.duong.fishing.user.UserRepository;
import io.jsonwebtoken.JwtException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResult register(RegisterRequest request) {
        String username = normalize(request.username());
        String password = request.password();

        if (userRepository.existsByUsername(username)) {
            throw new ApiException(HttpStatus.CONFLICT, "Username is already taken");
        }

        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole(Role.PLAYER);
        user.setCoins(0);
        user.setCreatedAt(Instant.now());

        return issueTokens(userRepository.save(user));
    }

    @Transactional
    public AuthResult login(LoginRequest request) {
        String username = normalize(request.username());

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        return issueTokens(user);
    }

    @Transactional
    public AuthResult refresh(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Refresh token is required");
        }

        String jti = extractJti(refreshToken);
        RefreshToken stored = refreshTokenRepository.findByJti(jti)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Invalid refresh token"));

        if (stored.isRevoked() || stored.getExpiresAt().isBefore(Instant.now())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Refresh token has expired or been revoked");
        }

        // Rotate: revoke the old token before issuing a new pair.
        stored.setRevoked(true);

        return issueTokens(stored.getUser());
    }

    @Transactional
    public void logout(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            return;
        }

        String jti = extractJtiOrNull(refreshToken);
        if (jti != null) {
            refreshTokenRepository.revokeByJti(jti);
        }
    }

    private AuthResult issueTokens(User user) {
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        RefreshToken refreshTokenEntity = new RefreshToken();
        refreshTokenEntity.setUser(user);
        refreshTokenEntity.setJti(jwtService.extractJti(refreshToken));
        refreshTokenEntity.setExpiresAt(jwtService.extractExpiration(refreshToken));
        refreshTokenEntity.setRevoked(false);
        refreshTokenEntity.setCreatedAt(Instant.now());
        refreshTokenRepository.save(refreshTokenEntity);

        return new AuthResult(accessToken, refreshToken);
    }

    private String extractJti(String token) {
        try {
            return jwtService.extractJti(token);
        } catch (JwtException | IllegalArgumentException e) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid refresh token");
        }
    }

    private String extractJtiOrNull(String token) {
        try {
            return jwtService.extractJti(token);
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}
