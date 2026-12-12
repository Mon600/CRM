package app.domain.port.security;

import app.domain.model.base.BaseTokenModel;

import java.util.UUID;

public interface RefreshTokenProvider<T extends BaseTokenModel> extends TokenProvider<T>{
    void revokeAllTokens(UUID uuid);
}