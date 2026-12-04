package app.domain.service.impl;


import app.domain.model.AccessToken;
import app.domain.model.RefreshToken;
import app.domain.model.Role;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service

public class AuthService {
    private final RefreshTokenServiceImpl refreshTokenService;
    private final AccessTokenServiceImpl accessTokenService;
    private final int accessTokenExpiredMinutes;
    private final int refreshTokenExpiredMinutes;

    public AuthService(
            RefreshTokenServiceImpl refreshTokenService,
            AccessTokenServiceImpl accessTokenService,
            @Value("${JWT_ACCESS_EXPIRED_AT_MINUTES}") int accessTokenExpiredMinutes,
            @Value("${JWT_REFRESH_EXPIRED_AT_DAYS}") int refreshTokenExpiredMinutes
    ) {
        this.refreshTokenService = refreshTokenService;
        this.accessTokenService = accessTokenService;
        this.accessTokenExpiredMinutes = accessTokenExpiredMinutes;
        this.refreshTokenExpiredMinutes = refreshTokenExpiredMinutes;
    }


    public String generateAccessToken(String clientId, String role) {
        AccessToken accessToken = new AccessToken(
            UUID.fromString(clientId),
            Role.valueOf(role),
            accessTokenExpiredMinutes);
        return accessTokenService.generateToken(accessToken);
    }

    public String generateRefreshToken(String clientId) {
        RefreshToken refreshToken = new RefreshToken(
            UUID.fromString(clientId),
            refreshTokenExpiredMinutes
        );
        return refreshTokenService.generateToken(refreshToken);
    }

    public boolean validateAccessToken(String token) {
        return accessTokenService.validateToken(token);
    }

    public boolean validateRefreshToken(String token) {
        return refreshTokenService.validateToken(token);
    }

    public String getSubject(String token) {
        Claims claims = refreshTokenService.getClaims(token);
        return refreshTokenService.getSubject(claims);
    }
}
