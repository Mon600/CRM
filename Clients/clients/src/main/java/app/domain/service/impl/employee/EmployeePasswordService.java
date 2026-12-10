package app.domain.service.impl.employee;

import app.domain.model.Employee;
import app.domain.model.Role;
import app.domain.port.repository.EmployeeRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.cache.base.BaseCacheRepository;
import app.domain.service.base.AbstractPasswordService;
import org.springframework.security.crypto.password.PasswordEncoder;


public class EmployeePasswordService extends AbstractPasswordService<Employee> {
    public EmployeePasswordService(
            EmployeeRepository employeeRepository,
            RefreshTokenRepository refreshTokenRepository,
            BaseCacheRepository<String> cacheRepository,
            PasswordEncoder passwordEncoder) {
        String prefix = Role.EMPLOYEE.name() + "_";
        super(employeeRepository, refreshTokenRepository, cacheRepository, passwordEncoder, prefix);
    }
}