package app.api.grpc.mapper;

import app.api.grpc.mapper.base.BaseUserGrpcMapper;
import app.api.grpc.mapper.config.GrpcMapperConfig;
import app.application.cases.user.results.BaseUserResult;
import app.generated.DataResponse;
import org.mapstruct.Mapper;

@Mapper(config = GrpcMapperConfig.class)
public interface EmployeeGrpcMapper extends BaseUserGrpcMapper<BaseUserResult, DataResponse> {}