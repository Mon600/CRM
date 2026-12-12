package app.infrastructure.persistence.entity;

import app.infrastructure.persistence.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "refresh_tokens", indexes = {
        @Index(name = "idx_user_id", columnList = "user_uuid"),
        @Index(name = "idx_hash_and_revoked", columnList = "token_hash, revoked")
})
public class RefreshTokenEntity implements BaseEntity {
    @Version
    @Builder.Default
    private Long version = 0L;

    @Id
    private UUID id;

    @Column(name = "token_hash", nullable = false, updatable = false, unique = true, length = 64)
    private String hashedToken;

    @Column(name = "expires_at", nullable = false, updatable = false)
    private LocalDateTime expiresAt;

    @Column(name =  "user_uuid", nullable = false, updatable = false)
    private UUID userId;

    @Column(name = "user_role", nullable = false, updatable = false)
    private String userRole;

    @Column(name = "revoked", nullable = false)
    @Builder.Default
    private Boolean revoked = false;

    @CreationTimestamp
    @Column(name = "created_at")
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;
}