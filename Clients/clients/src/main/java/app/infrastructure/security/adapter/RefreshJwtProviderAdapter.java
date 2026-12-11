package app.infrastructure.security.adapter;

import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.infrastructure.persistence.adapter.RefreshTokenRepositoryAdapter;
import app.infrastructure.security.adapter.base.BaseJwtProviderAdapter;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class RefreshJwtProviderAdapter extends BaseJwtProviderAdapter<RefreshToken> {
    private final RefreshTokenRepositoryAdapter repository;

    public RefreshJwtProviderAdapter(
            @Value("${JWT_REFRESH_SECRET_KEY}")String secret,
            @Value("${JWT_ACCESS_EXPIRED_AT_MINUTES}")int expiration,
            RefreshTokenRepositoryAdapter repository
    ) {
        super(secret, expiration);
        this.repository = repository;
    }

    @Override
    public RefreshToken getToken(UUID subject, Role role) {
        Instant now = Instant.now();
        UUID jti = UUID.randomUUID();
        Instant expirationDate = now.plus(super.getExpiration(), ChronoUnit.DAYS);

        String token = Jwts.builder()
                .subject(subject.toString())
                .id(jti.toString())
                .claim("role", role.toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(super.getExpiration(), ChronoUnit.DAYS)))
                .signWith(super.getSecretKey())
                .compact();
        RefreshToken refreshToken = new RefreshToken(jti, hashToken(token), role, subject, expirationDate, false);
        repository.save(refreshToken);
        refreshToken.setToken(token);
        return refreshToken;
    }

    @Override
    public void revokeToken(String token) {
        repository.deleteByHash(hashToken(token));
    }

    public void revokeAllTokens(UUID subject) {
        repository.deleteAllByUserId(subject);
    }

    @Override
    public Boolean validateToken(UUID jti, Role role) {
        RefreshToken existsToken = repository.getById(jti).orElseThrow(() -> new NoSuchElementException("Token not found"));
        if (existsToken.getRevoked()) {
            return false;
        }
        return existsToken.getRole().toString().equals(role.toString());
    }

    @Override
    public RefreshToken validateAndGetToken(String token) {
        Claims claims = getClaims(token);
        Instant expiresAt = claims.getExpiration().toInstant();
        UUID jti = UUID.fromString(claims.get("jti").toString());
        Role role = Role.valueOf(claims.get("role").toString());
        UUID subject = UUID.fromString(claims.get("subject").toString());
        if (!validateToken(jti, role)) {
            return null;
        }
        return new RefreshToken(jti, token, role, subject, expiresAt, false);
    }
}