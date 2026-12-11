package app.infrastructure.persistence.adapter;

import app.domain.model.Client;
import app.domain.port.repository.ClientRepository;
import app.infrastructure.persistence.adapter.base.BaseUserRepositoryAdapter;
import app.infrastructure.persistence.entity.ClientEntity;
import app.infrastructure.persistence.jpa.ClientJpaRepository;
import app.infrastructure.persistence.mapper.ClientPersistenceMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ClientRepositoryAdapter
        extends BaseUserRepositoryAdapter<
        Client,
        ClientEntity,
        ClientPersistenceMapper,
        ClientJpaRepository> implements ClientRepository {
    public ClientRepositoryAdapter(ClientJpaRepository repository, ClientPersistenceMapper mapper) {
        super(repository, mapper);
    }

}