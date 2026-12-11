package app.infrastructure.persistence.jpa.base;

import app.infrastructure.persistence.entity.base.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;
import java.util.UUID;

@NoRepositoryBean
public interface EmailSearchableRepository<E extends UserEntity> extends JpaRepository<E, UUID> {
    Optional<E> findByEmail(String email);
}