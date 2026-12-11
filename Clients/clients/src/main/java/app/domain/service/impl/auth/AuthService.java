package app.domain.service.impl.auth;

import app.domain.model.AccessToken;
import app.domain.model.RefreshToken;
import app.domain.service.base.TokenService;

import lombok.AllArgsConstructor;


@AllArgsConstructor
public class AuthService {
    private final TokenService<RefreshToken> refreshTokenService;
    private final TokenService<AccessToken> accessTokenService;

    public boolean validateTokenPair(String accessToken, String refreshToken) {

        String accessSubject = accessTokenService.getSubject(accessToken);
        String refreshSubject = refreshTokenService.getSubject(refreshToken);
        String accessJti = accessTokenService.getJti(accessToken);
        String refreshJti = refreshTokenService.getJti(refreshToken);
        if (!accessSubject.equals(refreshSubject) || !accessJti.equals(refreshJti)) {
            return false;
        }
        return accessTokenService.validateToken(accessToken) && refreshTokenService.validateToken(refreshToken);
    }


    public AccessToken generateAccessByRefreshToken(String refreshToken) {
        RefreshToken token = refreshTokenService.validateAndGetToken(refreshToken);
        return accessTokenService.generateToken(
                token.getSubject(),
                token.getRole()
        );
    }

    public void deleteTokens(String accessToken, String refreshToken) {
        accessTokenService.revokeToken(accessToken);
        refreshTokenService.revokeToken(refreshToken);
    }
}