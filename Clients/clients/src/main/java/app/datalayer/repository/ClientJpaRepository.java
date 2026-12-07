package app.datalayer.repository;

import app.datalayer.entity.ClientEntity;

import java.util.UUID;

public interface ClientJpaRepository extends EmailSearchableRepository<ClientEntity, UUID> {
}
