package app.domain.model;

import app.domain.model.base.BaseTokenModel;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class RefreshToken extends BaseTokenModel {
    private Boolean revoked;

    public RefreshToken(
            UUID jti,
            String token,
            Role role,
            UUID subject,
            Instant expiresAt,
            Boolean revoked) {
        super(jti, token, role, subject, expiresAt);
        this.revoked = revoked;
    }
}