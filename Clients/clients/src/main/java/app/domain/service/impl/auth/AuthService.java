package app.domain.service.impl.auth;

import app.domain.model.AccessToken;
import app.domain.model.RefreshToken;
import app.domain.service.impl.common.AccessTokenServiceImpl;
import app.domain.service.impl.common.RefreshTokenServiceImpl;
import lombok.AllArgsConstructor;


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

    public void deleteToken(String accessToken, String refreshToken) {
        accessTokenService.revokeToken(accessToken);
        refreshTokenService.deleteToken(refreshToken);
    }
}