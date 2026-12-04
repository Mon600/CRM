package app.domain.service;


import app.domain.model.base.BaseTokenModel;
import app.domain.model.Role;
import io.jsonwebtoken.Claims;

public interface TokenService <T extends BaseTokenModel> {

    String generateToken(T data);

    Claims getClaims(String token);

    String getSubject(Claims claims);

    Role getRole(Claims claims);

    boolean validateToken(String token);
}
