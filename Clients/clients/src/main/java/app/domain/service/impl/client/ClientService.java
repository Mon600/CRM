package app.domain.service.impl.client;

import app.domain.model.Client;
import app.domain.repository.ClientRepository;
import app.domain.service.base.AbstractUserService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ClientService extends AbstractUserService<Client, UUID> {
    public ClientService(
            ClientRepository clientRepository,
            ClientPasswordService passwordService
    ) {
        super(passwordService, clientRepository);
    }

}
