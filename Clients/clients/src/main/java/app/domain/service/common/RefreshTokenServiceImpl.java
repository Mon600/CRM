package app.domain.service.common;

import app.domain.model.base.BaseTokenModel;
import app.domain.port.security.RefreshTokenProvider;
import app.domain.service.base.RefreshTokenService;

import java.util.UUID;


public class RefreshTokenServiceImpl<T extends BaseTokenModel>
        extends TokenServiceImpl<T, RefreshTokenProvider<T>>
        implements RefreshTokenService<T> {

    public RefreshTokenServiceImpl(RefreshTokenProvider<T> tokenProvider) {
        super(tokenProvider);
    }

    @Override
    public void revokeAll(UUID uuid) {
        tokenProvider.revokeAllTokens(uuid);
    }
}