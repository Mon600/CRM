package app.domain.service.base;

import app.domain.model.base.BaseTokenModel;

import java.util.UUID;

public interface RefreshTokenService<T extends BaseTokenModel> extends TokenService<T> {
    void revokeAll(UUID subject);
}