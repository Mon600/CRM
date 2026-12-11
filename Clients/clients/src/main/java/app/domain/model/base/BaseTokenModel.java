package app.domain.model.base;

import app.domain.model.Role;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public abstract class BaseTokenModel extends BaseModel {
    private UUID jti;
    private String token;
    private Role role;
    private UUID subject;
    private Instant expiresAt;

    public BaseTokenModel(UUID jti, String token, Role role, UUID subject, Instant expiresAt) {
        this.jti = jti;
        this.token = token;
        this.role = role;
        this.subject = subject;
        this.expiresAt = expiresAt;
    }

    public BaseTokenModel(UUID subject, Instant expiresAt) {
        this.subject = subject;
        this.expiresAt = expiresAt;
    }
}