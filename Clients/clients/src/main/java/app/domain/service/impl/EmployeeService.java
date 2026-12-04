package app.domain.service.impl;


import app.datalayer.entity.EmployeeEntity;
import app.datalayer.repository.EmployeeRepository;
import app.domain.model.Employee;
import app.domain.service.base.AbstractUserService;

import app.infrastructure.mapper.data.EmployeePersistenceMapper;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

public class EmployeeService extends AbstractUserService<Employee, EmployeeEntity, UUID> {
    public EmployeeService(
            EmployeeRepository employeeRepository,
            EmployeePersistenceMapper employeeMapper,
            PasswordEncoder passwordEncoder
    ) {
        super(employeeRepository, employeeMapper, passwordEncoder);
    }
}
