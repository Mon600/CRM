package app.domain.service.impl.employee;


import app.domain.model.Employee;
import app.domain.port.repository.EmployeeRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.service.base.AbstractUserService;

public class EmployeeService extends AbstractUserService<Employee> {
    public EmployeeService(
            EmployeeRepository employeeRepository,
            EmployeePasswordService passwordService,
            RefreshTokenRepository refreshTokenRepository
    ) {
        super(passwordService, employeeRepository, refreshTokenRepository);
    }
}