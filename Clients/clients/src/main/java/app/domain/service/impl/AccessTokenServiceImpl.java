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
import java.time.temporal.ChronoUnit;
import java.util.Date;


@Service
public class AccessTokenServiceImpl  extends AbstractTokenService<AccessToken> {
    public AccessTokenServiceImpl(
            @Value("${JWT_ACCESS_SECRET_KEY}") String secretKey
    ) {
        super(secretKey);
    }

    @Override
    public String generateToken(AccessToken data) {
        Instant now = Instant.now();
        return Jwts.builder()
            .subject(data.getSubject().toString())
            .claim("role", data.getRole())
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plus(data.getExpiredAt(), ChronoUnit.MINUTES)))
            .signWith(secretKey)
            .compact();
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
