package app.domain.repository;

import app.domain.model.Client;
import app.domain.repository.base.BaseUserRepository;

import java.util.UUID;

public interface ClientRepository extends BaseUserRepository<Client, UUID> {
}
