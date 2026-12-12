package app.infrastructure.config;

import app.domain.model.Client;
import app.domain.model.Employee;
import app.domain.port.repository.base.BaseUserRepository;
import app.infrastructure.persistence.adapter.base.BaseUserRepositoryAdapter;
import app.infrastructure.persistence.entity.ClientEntity;
import app.infrastructure.persistence.entity.EmployeeEntity;
import app.infrastructure.persistence.jpa.ClientJpaRepository;
import app.infrastructure.persistence.jpa.EmployeeJpaRepository;
import app.infrastructure.persistence.mapper.BaseUserPersistenceMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RepositoryConfig {
    @Bean
    public BaseUserRepository<Client> clientRepository(
            BaseUserPersistenceMapper<Client, ClientEntity> mapper,
            ClientJpaRepository repository) {
        return new BaseUserRepositoryAdapter<>(repository, mapper);
    }

    @Bean
    public BaseUserRepository<Employee> employeeRepository(
            BaseUserPersistenceMapper<Employee, EmployeeEntity> mapper,
            EmployeeJpaRepository repository
    ) {
        return new BaseUserRepositoryAdapter<>(repository, mapper);
    }
}