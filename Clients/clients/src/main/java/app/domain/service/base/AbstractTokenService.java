package app.domain.service.base;

import app.domain.model.base.BaseTokenModel;
import app.domain.model.Role;
import app.domain.service.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

public abstract class AbstractTokenService<T extends BaseTokenModel> implements TokenService<T> {
    protected final SecretKey secretKey;

    public AbstractTokenService(String secretKey) {
        this.secretKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public Claims getClaims(String token) {
        return Jwts.parser()
            .verifyWith(secretKey)
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    @Override
    public String getSubject(Claims claims) {
        return claims.getSubject();
    }

    @Override
    public abstract Role getRole(Claims claims);

    @Override
    public boolean validateToken(String token) {
        Claims claims = getClaims(token);
        String subject = getSubject(claims);
        return subject != null;
    }
}
