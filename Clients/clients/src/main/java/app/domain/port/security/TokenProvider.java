package app.domain.port.security;

import app.domain.model.Role;
import app.domain.model.base.BaseTokenModel;

import java.util.UUID;

public interface TokenProvider<T extends BaseTokenModel> {
    T getToken(UUID subject, Role role);

    Role getRole(String token);

    String getSubject(String token);

    String getJti(String token);

    Boolean validateToken(UUID jti, Role role);

    T validateAndGetToken(String token);

    void revokeToken(String token);
}