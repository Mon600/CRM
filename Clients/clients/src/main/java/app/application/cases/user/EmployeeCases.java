package app.application.cases.user;

import app.application.cases.user.base.UserCases;
import app.application.cases.user.results.BaseUserResult;
import app.application.mapper.employee.EmployeeCommandMapper;
import app.application.mapper.employee.EmployeeResultMapper;
import app.domain.model.Employee;
import app.domain.service.base.UserService;
import org.springframework.stereotype.Service;

@Service("EmployeeCases")
public class EmployeeCases extends UserCases<Employee, BaseUserResult> {
    public EmployeeCases(
            UserService<Employee> service,
            EmployeeResultMapper resultMapper,
            EmployeeCommandMapper commandMapper
    ) {
        super(service, resultMapper, commandMapper);
    }
}