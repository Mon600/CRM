package app.application.mapper.employee;

import app.application.cases.auth.commands.RegisterCommand;
import app.application.cases.user.commands.EditCommand;
import app.application.mapper.base.UserCommandMapper;
import app.application.mapper.config.ApplicationMapperConfig;
import app.domain.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = ApplicationMapperConfig.class)
public interface EmployeeCommandMapper extends UserCommandMapper<Employee> {
    @Mapping(target = "role", constant = "EMPLOYEE")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hashedPassword", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "phoneNumber", source = "phone")
    @Mapping(target = "version", ignore = true)
    Employee fromRegister(RegisterCommand command);

    @Mapping(target = "role", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hashedPassword", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "phoneNumber", source = "phone")
    @Mapping(target = "version", ignore = true)
    Employee fromEdit(EditCommand command);
}