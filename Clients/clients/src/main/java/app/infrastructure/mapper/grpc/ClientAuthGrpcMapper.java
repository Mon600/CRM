package app.infrastructure.mapper.grpc;

import app.domain.model.Client;
import app.generated.RegisterRequest;
import app.infrastructure.mapper.config.GrpcMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = GrpcMapperConfig.class)
public interface ClientAuthGrpcMapper extends AuthGrpcMapper<Client> {
    @Mapping(target = "role", constant = "CLIENT")
    @Mapping(source = "phone", target = "phoneNumber")
    Client fromRegisterDtoToDomain(RegisterRequest requestDto);
}
