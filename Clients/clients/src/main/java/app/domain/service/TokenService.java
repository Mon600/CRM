package app.domain.service;


import app.domain.model.Role;
import app.domain.model.base.BaseTokenModel;
import io.jsonwebtoken.Claims;

import java.util.UUID;

/**
 * @param <T> - Token Domain type
 */

public interface TokenService <T extends BaseTokenModel> {

    T generateToken(UUID subject, Role role);

    Claims getClaims(String token);

    String getSubject(Claims claims);

    Role getRole(Claims claims);

    boolean validateToken(String token);
}