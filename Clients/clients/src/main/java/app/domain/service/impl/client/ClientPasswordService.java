package app.domain.service.impl.client;

import app.domain.model.Client;
import app.domain.model.Role;
import app.domain.repository.ClientRepository;
import app.domain.repository.base.BaseCacheRepository;
import app.domain.service.base.AbstractPasswordService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ClientPasswordService extends AbstractPasswordService<Client, UUID> {
    public ClientPasswordService(
            ClientRepository repository,
            @Qualifier("resetTokenCache") BaseCacheRepository<String> cacheRepository,
            PasswordEncoder passwordEncoder) {
        String prefix = Role.CLIENT.name() + "_";
        super(repository, cacheRepository, passwordEncoder, prefix);
    }
}
