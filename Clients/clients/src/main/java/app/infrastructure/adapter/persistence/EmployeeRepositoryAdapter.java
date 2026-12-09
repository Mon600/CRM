package app.infrastructure.adapter.persistence;

import app.datalayer.entity.EmployeeEntity;
import app.datalayer.repository.EmployeeJpaRepository;
import app.domain.model.Employee;
import app.domain.repository.EmployeeRepository;
import app.infrastructure.adapter.persistence.base.BaseUserRepositoryAdapter;
import app.infrastructure.mapper.data.EmployeePersistenceMapper;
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
