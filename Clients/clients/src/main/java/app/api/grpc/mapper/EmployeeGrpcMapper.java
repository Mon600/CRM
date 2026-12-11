package app.api.grpc.mapper;

import app.api.grpc.mapper.config.GrpcMapperConfig;
import app.application.cases.user.commands.EditCommand;
import app.application.cases.user.results.BaseUserResult;
import app.generated.DataRequest;
import app.generated.DataResponse;
import org.mapstruct.Mapper;

import java.util.UUID;

@Mapper(config = GrpcMapperConfig.class)
public interface EmployeeGrpcMapper {
    DataResponse toProto(BaseUserResult baseUserResult);
    BaseUserResult toApplication(DataRequest employeeMessage);
    EditCommand toEditCommand(UUID uuid, DataRequest dataRequest);
}