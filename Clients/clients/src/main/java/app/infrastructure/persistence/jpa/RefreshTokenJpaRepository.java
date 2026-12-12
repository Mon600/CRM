package app.infrastructure.persistence.jpa;

import app.infrastructure.persistence.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, UUID> {
    Optional<RefreshTokenEntity> findTokenByHashedTokenAndRevokedFalse(String token_hash);
    Optional<String> findFirstUserRoleByUserIdAndRevokedFalseOrderByCreatedAtDesc(UUID userId);
    void deleteTokenByHashedTokenAndRevokedFalse(String token_hash);
    void deleteAllByUserId(UUID userId);
}