package app.domain.repository;

import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.domain.repository.base.BaseRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends BaseRepository<RefreshToken, UUID> {
    Optional<RefreshToken> findByHash(String token);
    Optional<Role> findRoleByUuid(UUID userId);
    void deleteByHash(String token);
    void revokeByHash(String token);
}
