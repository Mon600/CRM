package app.infrastructure.mapper.grpc;

import app.domain.model.base.BaseTokenModel;
import app.generated.TokenPairResponse;
import app.generated.isValidTokenResponse;
import app.infrastructure.mapper.config.GrpcMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(config = GrpcMapperConfig.class)
public interface TokenGrpcMapper {

    @Mapping(source = "access", target = "accessToken")
    @Mapping(source = "refresh", target = "refreshToken")
    TokenPairResponse ToTokenPairResponse(String access, String refresh);

    default isValidTokenResponse toValidTokenResponse(boolean isValid) {
        return isValidTokenResponse.newBuilder()
                .setIsValid(isValid).build();
    }

    default String TokenToString(BaseTokenModel<UUID> token) {
        return token.getRawToken();
    }

}
