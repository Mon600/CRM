package app.domain.service.impl;

import app.domain.model.AccessToken;
import app.domain.model.Role;
import app.domain.service.base.AbstractTokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;


@Service
public class AccessTokenServiceImpl extends AbstractTokenService<AccessToken, UUID> {
    public AccessTokenServiceImpl(
            @Value("${JWT_ACCESS_SECRET_KEY}") String secretKey,
            @Value("${JWT_ACCESS_EXPIRED_AT_MINUTES}") int expiredMinutes
    ) {
        super(secretKey, expiredMinutes);
    }

    @Override
    public Role getRole(Claims claims) {
        String role = (String) claims.get("role");
        if (role == null) {
            return null;
        }
        return Role.valueOf(claims.get("role", String.class));
    }

    @Override
    public AccessToken generateToken(UUID subject, Role role) {
        Instant now = Instant.now();
        Instant expiration = now.plus(expiredTime, ChronoUnit.MINUTES);
        LocalDateTime expiresAt = LocalDateTime.ofInstant(expiration, ZoneOffset.UTC);
        String jti = UUID.randomUUID().toString();
        String rawToken = Jwts.builder()
                .subject(subject.toString())
                .claim("role", role.toString())
                .claim("jti", role.toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(expiredTime, ChronoUnit.MINUTES)))
                .signWith(secretKey)
                .compact();
        return new AccessToken(subject, expiresAt, rawToken, role);
    }

    @Override
    public boolean validateToken(String token) {
        if (token == null) {
            return false;
        }
        try {
            Claims claims = getClaims(token);
            String subject = getSubject(claims);
            Role role = getRole(claims);
            return subject != null  && role != null;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

}
