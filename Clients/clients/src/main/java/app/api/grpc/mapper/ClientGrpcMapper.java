package app.api.grpc.mapper;


import app.api.grpc.mapper.base.BaseUserGrpcMapper;
import app.api.grpc.mapper.config.GrpcMapperConfig;
import app.application.cases.user.results.ClientResult;
import app.generated.ClientDataResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(config = GrpcMapperConfig.class)
public interface ClientGrpcMapper extends BaseUserGrpcMapper<ClientResult, ClientDataResponse> {
    @Mapping(source = "dto.userResult", target = "userData")
    @Mapping(source = "lastConsult", target = "lastConsult")
    ClientDataResponse toProto(ClientResult dto);
}