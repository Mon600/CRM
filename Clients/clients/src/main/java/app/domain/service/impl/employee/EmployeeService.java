package app.domain.service.impl.employee;


import app.domain.model.Employee;
import app.domain.repository.EmployeeRepository;
import app.domain.service.base.AbstractUserService;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EmployeeService extends AbstractUserService<Employee, UUID> {
    public EmployeeService(
            EmployeeRepository employeeRepository,
            EmployeePasswordService passwordService
    ) {
        super(passwordService, employeeRepository);
    }
}
