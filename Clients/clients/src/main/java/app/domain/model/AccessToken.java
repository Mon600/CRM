package app.domain.model;

import app.domain.model.base.BaseTokenModel;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class AccessToken extends BaseTokenModel<UUID> {
    private final Role role;

    public AccessToken(
            UUID subject,
            LocalDateTime expiresAt,
            String rawToken,
            Role role) {
        super(rawToken, subject, expiresAt);
        this.role = role;
    }
}
