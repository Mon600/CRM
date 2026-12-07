package app.datalayer.repository;

import app.datalayer.entity.RefreshTokenEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, UUID> {
    Optional<RefreshTokenEntity> findTokenByHashedTokenAndRevokedFalse(String token_hash);
    Optional<String> findFirstUserRoleByUserIdAndRevokedFalseOrderByCreatedAtDesc(UUID userId);
    void deleteTokenByHashedTokenAndRevokedFalse(String token_hash);
    @Modifying(clearAutomatically = true)
    @Query("UPDATE RefreshTokenEntity AS t SET t.revoked = true WHERE t.hashedToken = :tokenHash")
    void revokeByTokenHash(@Param("tokenHash") String tokenHash);
}
