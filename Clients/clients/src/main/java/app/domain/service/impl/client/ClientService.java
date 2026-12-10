package app.domain.service.impl.client;

import app.domain.model.Client;
import app.domain.port.repository.ClientRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.service.base.AbstractUserService;


public class ClientService extends AbstractUserService<Client> {
    public ClientService(
            ClientRepository clientRepository,
            RefreshTokenRepository refreshTokenRepository,
            ClientPasswordService passwordService
    ) {
        super(passwordService, clientRepository, refreshTokenRepository);
    }

}