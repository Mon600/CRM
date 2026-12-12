package app.infrastructure.persistence.entity;

import app.domain.model.Role;
import app.infrastructure.persistence.entity.base.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "client")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientEntity implements UserEntity {
    @Version
    @Builder.Default
    private Long version = 0L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "first_name", length = 128, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 128, nullable = false)
    private String lastName;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "phone_number", unique = true, length = 25)
    private String phoneNumber;

    @Column(name = "hashed_password")
    private String hashedPassword;

    @Column(name = "role", length = 32, nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "last_consult")
    private Instant lastConsult;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

}