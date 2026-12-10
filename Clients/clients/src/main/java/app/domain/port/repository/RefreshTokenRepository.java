package app.domain.port.repository;

import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.domain.port.repository.base.BaseRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends BaseRepository<RefreshToken> {
    Optional<RefreshToken> findByHash(String token);
    Optional<Role> findRoleByUuid(UUID userId);
    void deleteByHash(String token);
    void revokeByHash(String token);
    void deleteAllByUserId(UUID userId);
}
