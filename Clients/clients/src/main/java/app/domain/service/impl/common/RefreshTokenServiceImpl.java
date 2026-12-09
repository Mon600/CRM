package app.domain.service.impl.common;

import app.domain.exceptions.InvalidDataException;
import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.domain.repository.RefreshTokenRepository;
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
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl extends AbstractTokenService<RefreshToken, UUID> {
    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshTokenServiceImpl(
            @Value("${JWT_REFRESH_SECRET_KEY}") String secretKey,
            @Value("${JWT_REFRESH_EXPIRED_AT_DAYS}") int expiredDays,
            RefreshTokenRepository refreshTokenRepository) {
        super(secretKey, expiredDays);
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Override
    public Role getRole(Claims claims) {
        UUID uuid = claims.get("uuid", UUID.class);
        return refreshTokenRepository.findRoleByUuid(uuid)
                .orElseThrow(() -> new InvalidDataException("Invalid token"));
    }

    @Override
    public RefreshToken generateToken(UUID  subject, Role role) {
        Instant now = Instant.now();
        Instant expiration = now.plus(expiredTime, ChronoUnit.MINUTES);
        LocalDateTime expiresAt = LocalDateTime.ofInstant(expiration, ZoneOffset.UTC);
        String rawToken = Jwts.builder()
                .subject(subject.toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(expiredTime, ChronoUnit.DAYS)))
                .signWith(secretKey)
                .compact();
        RefreshToken token = new RefreshToken(subject, expiresAt, hashToken(rawToken), role, false);
        refreshTokenRepository.save(token);
        token.setToken(rawToken);
        return token;
    }

    @Override
    public boolean validateToken(String token) {
        try {
            validateAndGetToken(token);
            return true;
        } catch (InvalidDataException e) {
            return false;
        }
    }

    public RefreshToken validateAndGetToken(String token) {
        if (token == null) {
            throw new InvalidDataException("Invalid token");
        }
        try {
            Claims claims = getClaims(token);
            String subject = getSubject(claims);
            if (subject == null) {
                throw new InvalidDataException("Invalid token");
            }
            Optional<RefreshToken> existsTokenOpt = refreshTokenRepository.findByHash(hashToken(token));
            return existsTokenOpt.orElseThrow(() -> new InvalidDataException("Invalid token"));
        } catch (JwtException | IllegalArgumentException e) {
            throw new InvalidDataException("Invalid token");
        }
    }

    public void revokeToken(String token) {
        if (validateToken(token)) {
            refreshTokenRepository.revokeByHash(hashToken(token));
        } else  {
            throw new InvalidDataException("Invalid token");
        }
    }

    public void deleteToken(String token) {
        if (validateToken(token)) {
            refreshTokenRepository.deleteByHash(hashToken(token));
        } else  {
            throw new InvalidDataException("Invalid token");
        }
    }

}
