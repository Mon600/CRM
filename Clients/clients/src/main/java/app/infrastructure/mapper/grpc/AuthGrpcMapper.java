package app.infrastructure.mapper.grpc;

import app.domain.model.Client;
import app.generated.RegisterRequest;
import app.generated.TokenPairResponse;
import app.generated.isValidTokenResponse;
import app.infrastructure.mapper.config.GrpcMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = GrpcMapperConfig.class)
public interface AuthGrpcMapper {
    @Mapping(target = "role", constant = "CLIENT")
    @Mapping(source = "phone", target = "phoneNumber")
    Client fromRegisterDtoToDomain(RegisterRequest requestDto);

    @Mapping(source = "access", target = "accessToken")
    @Mapping(source = "refresh", target = "refreshToken")
    TokenPairResponse ToTokenPairResponse(String access, String refresh);

    default isValidTokenResponse toValidTokenResponse(boolean isValid) {
        return isValidTokenResponse.newBuilder()
                .setIsValid(isValid).build();
    }
}
