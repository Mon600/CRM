package app.domain.service.impl;

import app.domain.model.AccessToken;
import app.domain.model.RefreshToken;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class AuthService {
    private final RefreshTokenServiceImpl refreshTokenService;
    private final AccessTokenServiceImpl accessTokenService;


    public AccessToken generateAccessByRefreshToken(String refreshToken) {
        RefreshToken token = refreshTokenService.validateAndGetToken(refreshToken);
        return accessTokenService.generateToken(
                token.getSubject(),
                token.getRole()
        );
    }

    @Transactional
    public void revokeRefreshToken(String token) {
        refreshTokenService.revokeToken(token);
    }

    @Transactional(rollbackOn =  Exception.class)
    public void deleteToken(String refreshToken) {
        refreshTokenService.deleteToken(refreshToken);
    }
}
