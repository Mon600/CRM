package app.domain.model.base;

import lombok.Getter;

import java.util.UUID;

@Getter
public abstract class BaseTokenModel {
    UUID subject;
    int expiredAt;

    public BaseTokenModel(UUID subject, int expiredAt) {
        this.subject = subject;
        this.expiredAt = expiredAt;
    }
}
