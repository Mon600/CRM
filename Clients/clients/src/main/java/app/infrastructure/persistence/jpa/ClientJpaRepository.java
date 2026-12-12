package app.infrastructure.persistence.jpa;

import app.infrastructure.persistence.entity.ClientEntity;
import app.infrastructure.persistence.jpa.base.EmailSearchableRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientJpaRepository extends EmailSearchableRepository<ClientEntity> {
}