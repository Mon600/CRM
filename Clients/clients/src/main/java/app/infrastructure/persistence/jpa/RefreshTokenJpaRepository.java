package app.infrastructure.persistence.jpa;

import app.infrastructure.persistence.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, UUID> {
    Optional<RefreshTokenEntity> findTokenByHashedTokenAndRevokedFalse(String token_hash);
    Optional<String> findFirstUserRoleByUserIdAndRevokedFalseOrderByCreatedAtDesc(UUID userId);
    void deleteTokenByHashedTokenAndRevokedFalse(String token_hash);
    void deleteTokenByUserId(UUID userId);
    @Modifying(clearAutomatically = true)
    @Query("UPDATE RefreshTokenEntity AS t SET t.revoked = true WHERE t.hashedToken = :tokenHash")
    void revokeByTokenHash(@Param("tokenHash") String tokenHash);
}