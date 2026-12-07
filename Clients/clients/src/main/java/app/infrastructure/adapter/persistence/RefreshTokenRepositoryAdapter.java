package app.infrastructure.adapter.persistence;

import app.datalayer.entity.RefreshTokenEntity;
import app.datalayer.repository.RefreshTokenJpaRepository;
import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.domain.repository.RefreshTokenRepository;
import app.infrastructure.adapter.persistence.base.BaseRepositoryAdapter;
import app.infrastructure.mapper.data.RefreshTokenPersistenceMapper;
import org.springframework.stereotype.Repository;

import java.security.NoSuchAlgorithmException;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RefreshTokenRepositoryAdapter
        extends BaseRepositoryAdapter <
        RefreshToken,
        UUID,
        RefreshTokenEntity,
        RefreshTokenPersistenceMapper,
        RefreshTokenJpaRepository> implements RefreshTokenRepository {

    public RefreshTokenRepositoryAdapter(RefreshTokenJpaRepository repository, RefreshTokenPersistenceMapper mapper) {
        super(repository, mapper);
    }

    @Override
    public Optional<RefreshToken> findByHash(String token) {
        try {
            String hashedToken = mapper.hashToken(token);
            return repository.findTokenByHashedTokenAndRevokedFalse(hashedToken).map(mapper::toDomain);
        } catch (NoSuchAlgorithmException e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Role> findRoleByUuid(UUID userId) {
        return repository.findFirstUserRoleByUserIdAndRevokedFalseOrderByCreatedAtDesc(userId).map(Role::valueOf);

    }

    @Override
    public void deleteByHash(String token) {
        try {
            String hashedToken = mapper.hashToken(token);
            repository.deleteTokenByHashedTokenAndRevokedFalse(hashedToken);
        } catch (NoSuchAlgorithmException e) {
            return;
        }

    }

    @Override
    public void revokeByHash(String token) {
        try {
            String hashedToken = mapper.hashToken(token);
            repository.revokeByTokenHash(hashedToken);
        } catch (NoSuchAlgorithmException e) {
            return;
        }

    }
}
