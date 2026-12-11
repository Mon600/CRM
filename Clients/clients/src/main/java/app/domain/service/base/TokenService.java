package app.domain.service.base;


import app.domain.model.Role;
import app.domain.model.base.BaseTokenModel;

import java.util.UUID;

/**
 * @param <T> - Token Domain type
 */

public interface TokenService <T extends BaseTokenModel> {

    T generateToken(UUID subject, Role role);

    String getSubject(String token);

    Role getRole(String token);

    String getJti(String token);

    T validateAndGetToken(String token);

    boolean validateToken(String token);

    void revokeToken(String token);
}