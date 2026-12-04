package app.domain.model;

import app.domain.model.base.BaseTokenModel;

import java.util.UUID;

public class RefreshToken extends BaseTokenModel {
    public RefreshToken(UUID subject, int expiredAt) {
        super(subject, expiredAt);
    }
}
