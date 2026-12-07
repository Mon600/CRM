package app.domain.service.base;

import app.domain.model.base.BaseTokenModel;
import app.domain.model.Role;
import app.domain.service.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 *
 * @param <T> - TokenDomainModel
 * @param <ID> - Identification type
 * @param <P> - Principal DTO
 */
public abstract class AbstractTokenService<T extends BaseTokenModel<ID>, ID extends Serializable> implements TokenService<T, ID> {
    protected final SecretKey secretKey;
    protected final int expiredTime;

    public AbstractTokenService(String secretKey, int expiredTime) {
        this.secretKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        this.expiredTime = expiredTime;
    }


    @Override
    public Claims getClaims(String token) {
        return Jwts.parser()
            .verifyWith(secretKey)
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    public abstract T generateToken(ID subject, Role role);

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
