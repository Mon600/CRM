package app.infrastructure.persistence.adapter;

import app.infrastructure.persistence.entity.RefreshTokenEntity;
import app.infrastructure.persistence.jpa.RefreshTokenJpaRepository;
import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.domain.port.repository.RefreshTokenRepository;
import app.infrastructure.persistence.adapter.base.BaseRepositoryAdapter;
import app.infrastructure.persistence.mapper.RefreshTokenPersistenceMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class RefreshTokenRepositoryAdapter
        extends BaseRepositoryAdapter <
        RefreshToken,
        RefreshTokenEntity,
        RefreshTokenPersistenceMapper,
        RefreshTokenJpaRepository> implements RefreshTokenRepository {

    public RefreshTokenRepositoryAdapter(RefreshTokenJpaRepository repository, RefreshTokenPersistenceMapper mapper) {
        super(repository, mapper);
    }

    @Override
    public Optional<RefreshToken> findByHash(String token) {
        return repository.findTokenByHashedTokenAndRevokedFalse(token).map(mapper::toDomain);
    }

    @Override
    public Optional<Role> findRoleByUuid(UUID userId) {
        return repository.findFirstUserRoleByUserIdAndRevokedFalseOrderByCreatedAtDesc(userId).map(Role::valueOf);

    }

    @Override
    public void deleteByHash(String token) {
        repository.deleteTokenByHashedTokenAndRevokedFalse(token);
    }

    @Override
    public void revokeByHash(String token) {
        repository.revokeByTokenHash(token);
    }

    @Override
    public void deleteAllByUserId(UUID userId) {repository.deleteTokenByUserId(userId);}
}