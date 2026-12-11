package app.infrastructure.security.adapter;

import app.domain.model.AccessToken;
import app.domain.model.Role;
import app.infrastructure.redis.adapter.base.BaseRedisAdapter;
import app.infrastructure.security.adapter.base.BaseJwtProviderAdapter;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;


@Service
public class AccessJwtProviderAdapter extends BaseJwtProviderAdapter<AccessToken> {
    private static final String redisPrefix = "access_token_jti:";
    private final BaseRedisAdapter<String> redisAdapter;

    public AccessJwtProviderAdapter(
            @Value("${JWT_ACCESS_SECRET_KEY}")String secret,
            @Value("${JWT_ACCESS_EXPIRED_AT_MINUTES}")int expiration,
            @Qualifier("AccessTokenRedisRepository") BaseRedisAdapter<String> redisAdapter
    ) {
        super(secret, expiration);
        this.redisAdapter = redisAdapter;
    }

    @Override
    public AccessToken getToken(UUID subject, Role role) {
        Instant now = Instant.now();
        UUID jti = UUID.randomUUID();
        Instant expirationTime = now.plus(super.getExpiration(), ChronoUnit.MINUTES);
        String token = Jwts.builder()
                .subject(subject.toString())
                .id(jti.toString())
                .claim("role", role.toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expirationTime))
                .signWith(super.getSecretKey())
                .compact();
        return new AccessToken(jti, token, role, subject, expirationTime);
    }

    @Override
    public void revokeToken(String token) {
        String jti = getJti(token);
        redisAdapter.putCache(buildKey(jti), Boolean.toString(false));
    }

    @Override
    public Boolean validateToken(UUID jti, Role role) {
        if (redisAdapter.getByKey(buildKey(jti.toString())) != null) {
            return false;
        }
        return !role.toString().isBlank();
    }

    @Override
    public AccessToken validateAndGetToken(String token) {
        Claims claims = getClaims(token);
        Date exparationDate = claims.getExpiration();
        Role role = Role.valueOf(claims.get("role", String.class));
        UUID jti = UUID.fromString(claims.get("jti", String.class));
        validateToken(jti, role);
        UUID subject = UUID.fromString(claims.get("subject", String.class));
        if (!validateToken(jti, role)) {
            return null;
        }
        return new AccessToken(jti, token, role, subject, exparationDate.toInstant());
    }

    private String buildKey(String baseKey) {
        return redisPrefix + hashToken(baseKey);
    }
}