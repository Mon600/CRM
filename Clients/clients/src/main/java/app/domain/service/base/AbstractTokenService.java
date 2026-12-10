package app.domain.service.base;

import app.domain.model.base.BaseTokenModel;
import app.domain.model.Role;
import app.domain.service.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.UUID;

/**
 * Abstract token service for JWT tokens for different services and security keys
 * @param <T> - TokenDomainModel
 */
public abstract class AbstractTokenService<T extends BaseTokenModel> implements TokenService<T> {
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

    public abstract T generateToken(UUID subject, Role role);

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

    protected String hashToken(String rawToken) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(rawToken.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("No such algorithm");
        }
    }

    protected String getJti(Claims claims)
    {
        return (String) claims.get("jti");
    }
}
