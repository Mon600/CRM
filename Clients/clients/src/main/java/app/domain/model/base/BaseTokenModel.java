package app.domain.model.base;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public abstract class BaseTokenModel {
    private String token;
    private UUID subject;
    private LocalDateTime expiresAt;

    public BaseTokenModel(String rawToken, UUID subject, LocalDateTime expiresAt) {
        this.token = rawToken;
        this.subject = subject;
        this.expiresAt = expiresAt;
    }

    public BaseTokenModel(UUID subject, LocalDateTime expiresAt) {
        this.subject = subject;
        this.expiresAt = expiresAt;
    }

}
