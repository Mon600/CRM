package app.api.grpc.mapper;


import app.domain.model.Client;
import app.generated.ClientDataResponse;
import app.generated.DataRequest;
import app.generated.DataResponse;
import app.infrastructure.persistence.mapper.config.GrpcMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(config = GrpcMapperConfig.class)
public interface ClientGrpcMapper {
    @Mapping(source = "client", target = "userData")
    @Mapping(source = "lastConsult", target = "lastConsult")
    ClientDataResponse toProto(Client client);

    @Mapping(source = "phoneNumber", target = "phone")
    DataResponse toUserDataProto(Client client);

    @Mapping(source = "phone", target = "phoneNumber")
    @Mapping(target = "hashedPassword", ignore = true)
    Client toDomain(DataRequest clientMessage);
}