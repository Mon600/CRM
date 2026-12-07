package app.domain.service;


import app.domain.model.base.BaseTokenModel;
import app.domain.model.Role;
import io.jsonwebtoken.Claims;

import java.io.Serializable;
import java.util.UUID;

/**
 *
 * @param <T> - Token Domain type
 * @param <ID> - Identification type
 */

public interface TokenService <T extends BaseTokenModel<ID>, ID extends Serializable> {

    T generateToken(UUID subject, Role role);

    Claims getClaims(String token);

    String getSubject(Claims claims);

    Role getRole(Claims claims);

    boolean validateToken(String token);
}
