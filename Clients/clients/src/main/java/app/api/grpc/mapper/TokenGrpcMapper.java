package app.api.grpc.mapper;


import app.generated.TokenPairResponse;
import app.generated.isValidTokenResponse;
import app.infrastructure.persistence.mapper.config.GrpcMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(config = GrpcMapperConfig.class)
public interface TokenGrpcMapper {

    @Mapping(source = "access", target = "accessToken")
    @Mapping(source = "refresh", target = "refreshToken")
    TokenPairResponse ToTokenPairResponse(String access, String refresh);

    default isValidTokenResponse toValidTokenResponse(boolean isValid) {
        return isValidTokenResponse.newBuilder()
                .setIsValid(isValid).build();
    }

}