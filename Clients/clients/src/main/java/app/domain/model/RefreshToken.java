package app.domain.model;

import app.domain.annotation.Default;
import app.domain.model.base.BaseTokenModel;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class RefreshToken extends BaseTokenModel<UUID> {
    private Role role;
    private Boolean revoked = false;

    public RefreshToken(
            UUID subject,
            LocalDateTime expiredAt,
            String rawToken,
            Role role,
            Boolean revoked) {
        super(rawToken, subject, expiredAt);
        this.role = role;
        this.revoked = revoked;
    }

    @Default
    public RefreshToken(
            UUID subject,
            LocalDateTime expiredAt,
            Role role,
            Boolean revoked) {
        super(subject, expiredAt);
        this.role = role;
        this.revoked = revoked;
    }
}
