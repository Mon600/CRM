package app.domain.model;

import app.domain.model.base.BaseTokenModel;
import lombok.Getter;

import java.util.UUID;

@Getter
public class AccessToken extends BaseTokenModel {
    private final Role role;

    public AccessToken(UUID subject, Role role, int expiredAt) {
        super(subject, expiredAt);
        this.role = role;
    }
}
