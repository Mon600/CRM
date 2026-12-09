package app.infrastructure.mapper.grpc;

import app.domain.model.Employee;
import app.generated.RegisterRequest;
import app.infrastructure.mapper.config.GrpcMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = GrpcMapperConfig.class)
public interface EmployeeAuthGrpcMapper extends AuthGrpcMapper<Employee> {
    @Mapping(target = "role", constant = "EMPLOYEE")
    @Mapping(source = "phone", target = "phoneNumber")
    Employee fromRegisterDtoToDomain(RegisterRequest requestDto);
}
