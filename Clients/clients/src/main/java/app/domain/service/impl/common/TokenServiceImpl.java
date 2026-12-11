package app.domain.service.impl.common;

import app.domain.model.Role;
import app.domain.model.base.BaseTokenModel;
import app.domain.port.security.TokenProvider;
import app.domain.service.base.TokenService;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class TokenServiceImpl <T extends BaseTokenModel> implements TokenService<T> {
    private final TokenProvider<T> tokenProvider;

    @Override
    public T generateToken(UUID subject, Role role) {
        return tokenProvider.getToken(subject, role);
    }

    @Override
    public Role getRole(String token) {
        return tokenProvider.getRole(token);
    }

    @Override
    public String getSubject(String token) {
        return tokenProvider.getSubject(token);
    }

    public String getJti(String token) {
        return tokenProvider.getJti(token);
    }

    public T validateAndGetToken(String token) {
        return tokenProvider.validateAndGetToken(token);
    }

    public boolean validateToken(String token) {
        UUID jti = UUID.fromString(tokenProvider.getJti(token));
        Role role = tokenProvider.getRole(token);
        return tokenProvider.validateToken(jti, role);
    }

    public void revokeToken(String token) {
        tokenProvider.revokeToken(token);
    }
}