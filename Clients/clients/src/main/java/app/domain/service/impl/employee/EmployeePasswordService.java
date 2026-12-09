package app.domain.service.impl.employee;

import app.domain.model.Employee;
import app.domain.model.Role;
import app.domain.repository.EmployeeRepository;
import app.domain.repository.base.BaseCacheRepository;
import app.domain.service.base.AbstractPasswordService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EmployeePasswordService extends AbstractPasswordService<Employee, UUID> {
    public EmployeePasswordService(
            EmployeeRepository employeeRepository,
            @Qualifier("resetTokenCache") BaseCacheRepository<String> cacheRepository,
            PasswordEncoder passwordEncoder) {
        String prefix = Role.EMPLOYEE.name() + "_";
        super(employeeRepository, cacheRepository, passwordEncoder, prefix);
    }
}
