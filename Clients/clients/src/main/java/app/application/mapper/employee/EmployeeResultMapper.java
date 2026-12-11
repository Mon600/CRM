package app.application.mapper.employee;

import app.application.mapper.base.UserResultMapper;
import app.application.cases.user.results.BaseUserResult;
import app.application.mapper.config.ApplicationMapperConfig;
import app.domain.model.Employee;
import org.mapstruct.Mapper;

@Mapper(config = ApplicationMapperConfig.class)
public interface EmployeeResultMapper extends UserResultMapper<Employee, BaseUserResult> {

}