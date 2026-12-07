package app.infrastructure.adapter.persistence;

import app.datalayer.entity.ClientEntity;
import app.datalayer.repository.ClientJpaRepository;
import app.domain.model.Client;

import app.domain.repository.ClientRepository;
import app.infrastructure.adapter.persistence.base.BaseUserRepositoryAdapter;
import app.infrastructure.mapper.data.ClientPersistenceMapper;

import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class ClientRepositoryAdapter
        extends BaseUserRepositoryAdapter<
        Client,
        UUID,
        ClientEntity,
        ClientPersistenceMapper,
        ClientJpaRepository> implements ClientRepository {
    public ClientRepositoryAdapter(ClientJpaRepository repository, ClientPersistenceMapper mapper) {
        super(repository, mapper);
    }

}
