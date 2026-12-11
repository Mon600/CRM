package app.infrastructure.security.adapter.base;

import app.domain.model.Role;
import app.domain.model.base.BaseTokenModel;
import app.domain.port.security.TokenProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.UUID;

@Getter
public abstract class BaseJwtProviderAdapter<T extends BaseTokenModel> implements TokenProvider<T> {
    private final SecretKey secretKey;
    private final int expiration;

    public BaseJwtProviderAdapter(String secretKey, int expiration) {
        this.secretKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }

    protected Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    @Override
    public abstract T getToken(UUID subject, Role role);

    @Override
    public abstract void revokeToken(String token);

    @Override
    public Role getRole(String token) {
        Claims claims = getClaims(token);
        String roleName = claims.get("role", String.class);
        if (roleName == null) {
            return null;
        }
        return Role.valueOf(roleName);
    }

    @Override
    public abstract Boolean validateToken(UUID jti, Role role);

    @Override
    public abstract T validateAndGetToken(String token);

    @Override
    public String getSubject(String token) {
        Claims claims = getClaims(token);
        return claims.getSubject();
    }

    @Override
    public String getJti(String token)
    {
        Claims claims = getClaims(token);
        return claims.getId();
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
}