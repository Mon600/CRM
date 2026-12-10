package app.domain.service.impl.client;

import app.domain.model.Client;
import app.domain.model.Role;
import app.domain.port.repository.ClientRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.cache.base.BaseCacheRepository;
import app.domain.service.base.AbstractPasswordService;
import org.springframework.security.crypto.password.PasswordEncoder;


public class ClientPasswordService extends AbstractPasswordService<Client> {
    public ClientPasswordService(
            ClientRepository repository,
            RefreshTokenRepository refreshTokenRepository,
            BaseCacheRepository<String> cacheRepository,
            PasswordEncoder passwordEncoder) {
        String prefix = Role.CLIENT.name() + "_";
        super(repository, refreshTokenRepository, cacheRepository, passwordEncoder, prefix);
    }
}