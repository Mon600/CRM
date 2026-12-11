package app.domain.service.impl.client;

import app.domain.model.Client;
import app.domain.model.Role;
import app.domain.port.redis.base.BaseRedisRepository;
import app.domain.port.repository.ClientRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.security.PasswordHasher;
import app.domain.service.base.AbstractPasswordService;


public class ClientPasswordService extends AbstractPasswordService<Client> {
    public ClientPasswordService(
            ClientRepository repository,
            RefreshTokenRepository refreshTokenRepository,
            BaseRedisRepository<String> cacheRepository,
            PasswordHasher passwordHasher) {
        String prefix = Role.CLIENT.name() + "_";
        super(repository, refreshTokenRepository, cacheRepository, passwordHasher, prefix);
    }
}