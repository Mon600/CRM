package app.api.grpc.mapper;


import app.api.grpc.mapper.config.GrpcMapperConfig;
import app.application.cases.user.commands.EditCommand;
import app.application.cases.user.results.BaseUserResult;
import app.application.cases.user.results.ClientResult;
import app.generated.ClientDataResponse;
import app.generated.DataRequest;
import app.generated.DataResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;


@Mapper(config = GrpcMapperConfig.class)
public interface ClientGrpcMapper {
    @Mapping(source = "dto.userResult", target = "userData")
    @Mapping(source = "lastConsult", target = "lastConsult")
    ClientDataResponse toProto(ClientResult dto);

    DataResponse toUserDataProto(BaseUserResult userData);

    EditCommand toEditCommand(UUID uuid, DataRequest dataRequest);
}