package app.domain.service.impl;

import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.domain.service.base.AbstractTokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class RefreshTokenServiceImpl extends AbstractTokenService<RefreshToken> {

    public RefreshTokenServiceImpl(
            @Value("${JWT_REFRESH_SECRET_KEY}")String secretKey) {
        super(secretKey);
    }

    @Override
    public Role getRole(Claims claims) {
        return null;
    }

    @Override
    public String generateToken(RefreshToken data) {
        Instant now = Instant.now();
        return Jwts.builder()
            .subject(data.getSubject().toString())
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plus(data.getExpiredAt(), ChronoUnit.DAYS)))
            .signWith(secretKey)
            .compact();
    }
}
