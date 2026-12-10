package app.infrastructure.persistence.adapter;

import app.infrastructure.persistence.entity.EmployeeEntity;
import app.infrastructure.persistence.jpa.EmployeeJpaRepository;
import app.domain.model.Employee;
import app.domain.port.repository.EmployeeRepository;
import app.infrastructure.persistence.adapter.base.BaseUserRepositoryAdapter;
import app.infrastructure.persistence.mapper.EmployeePersistenceMapper;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class EmployeeRepositoryAdapter
        extends BaseUserRepositoryAdapter<
        Employee,
        UUID,
        EmployeeEntity,
        EmployeePersistenceMapper,
        EmployeeJpaRepository> implements EmployeeRepository {
    public EmployeeRepositoryAdapter(EmployeeJpaRepository repository, EmployeePersistenceMapper mapper) {
        super(repository, mapper);
    }
}