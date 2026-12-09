package app.infrastructure.mapper.grpc;

import app.domain.model.Employee;
import app.generated.DataMessage;
import app.generated.DataResponse;
import app.infrastructure.mapper.config.GrpcMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = GrpcMapperConfig.class)
public interface EmployeeGrpcMapper {
    @Mapping(source = "phoneNumber", target = "phone")
    DataResponse toProto(Employee employee);

    @Mapping(source = "phone", target = "phoneNumber")
    @Mapping(target = "hashedPassword", ignore = true)
    Employee toDomain(DataMessage employeeMessage);
}



