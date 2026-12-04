package app.domain.service.impl;

import app.datalayer.entity.ClientEntity;
import app.datalayer.repository.ClientRepository;
import app.domain.model.Client;
import app.domain.service.base.AbstractUserService;
import app.infrastructure.mapper.data.ClientPersistenceMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ClientService extends AbstractUserService<Client, ClientEntity, UUID> {
    public ClientService(
            ClientRepository clientRepository,
            ClientPersistenceMapper clientMapper,
            PasswordEncoder passwordEncoder
    ) {
        super(clientRepository, clientMapper, passwordEncoder);
    }

}
