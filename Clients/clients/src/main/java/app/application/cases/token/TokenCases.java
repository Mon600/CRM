package app.application.cases.token;

import app.application.cases.token.results.TokenPair;

import app.domain.model.AccessToken;
import app.domain.service.impl.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TokenCases {
    private final AuthService authService;

    @Transactional(rollbackFor = Exception.class, readOnly = true)
    public boolean validateTokens(TokenPair tokens) {
        return authService.validateTokenPair(tokens.accessToken(), tokens.refreshToken());
    }

    @Transactional(rollbackFor = Exception.class)
    public TokenPair refreshTokens(String refreshToken) {
        AccessToken token = authService.generateAccessByRefreshToken(refreshToken);
        return new TokenPair(token.getToken(), refreshToken);
    }

    @Transactional(rollbackFor = Exception.class)
    public void logout(TokenPair tokens) {
        authService.deleteTokens(tokens.accessToken(), tokens.refreshToken());
    }
}