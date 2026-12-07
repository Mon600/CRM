package app.domain.service.impl;

import app.domain.model.Client;
import app.domain.repository.ClientRepository;
import app.domain.service.base.AbstractUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ClientService extends AbstractUserService<Client, UUID> {
    public ClientService(
            ClientRepository clientRepository,
            PasswordEncoder passwordEncoder
    ) {
        super(clientRepository, passwordEncoder);
    }

}
