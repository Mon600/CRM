package app.domain.model.base;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public abstract class BaseTokenModel<ID extends Serializable> {
    private String rawToken;
    private ID subject;
    private LocalDateTime expiresAt;

    public BaseTokenModel(String rawToken, ID subject, LocalDateTime expiresAt) {
        this.rawToken = rawToken;
        this.subject = subject;
        this.expiresAt = expiresAt;
    }

    public BaseTokenModel(ID subject, LocalDateTime expiresAt) {
        this.subject = subject;
        this.expiresAt = expiresAt;
    }

}
