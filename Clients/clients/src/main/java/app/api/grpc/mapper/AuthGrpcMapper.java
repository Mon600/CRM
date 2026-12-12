package app.api.grpc.mapper;

import app.api.grpc.mapper.config.GrpcMapperConfig;
import app.application.cases.auth.commands.*;
import app.application.cases.token.results.TokenPair;
import app.generated.*;
import org.mapstruct.Mapper;

@Mapper(config = GrpcMapperConfig.class)
public interface AuthGrpcMapper {
    RegisterCommand fromRegisterDtoToDomain(RegisterRequest requestDto);
    LoginCommand fromLoginDtoToDomain(LoginRequest requestDto);
    ChangePasswordCommand fromChangePasswordDtoToDomain(ChangePasswordRequest requestDto);
    ResetPasswordCommand fromResetPasswordDtoToDomain(ResetPasswordRequest requestDto);
    ResetTokenCommand fromResetTokenDtoToDomain(ResetTokenRequest requestDto);
    TokenPairResponse fromTokenDtoToTokenResponse(TokenPair dto);
}