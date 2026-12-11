package app.domain.service.impl.employee;

import app.domain.model.Employee;
import app.domain.model.Role;
import app.domain.port.redis.base.BaseRedisRepository;
import app.domain.port.repository.EmployeeRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.security.PasswordHasher;
import app.domain.service.base.AbstractPasswordService;


public class EmployeePasswordService extends AbstractPasswordService<Employee> {
    public EmployeePasswordService(
            EmployeeRepository employeeRepository,
            RefreshTokenRepository refreshTokenRepository,
            BaseRedisRepository<String> cacheRepository,
            PasswordHasher passwordHasher) {
        String prefix = Role.EMPLOYEE.name() + "_";
        super(employeeRepository, refreshTokenRepository, cacheRepository, passwordHasher, prefix);
    }
}