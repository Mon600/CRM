package app.domain.repository;
import app.domain.model.Employee;
import app.domain.repository.base.BaseUserRepository;

import java.util.UUID;

public interface EmployeeRepository extends BaseUserRepository<Employee, UUID> {
}
