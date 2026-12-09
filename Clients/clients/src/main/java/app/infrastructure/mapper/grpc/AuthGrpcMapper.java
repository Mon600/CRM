package app.infrastructure.mapper.grpc;

import app.domain.model.base.BaseUserModel;
import app.generated.RegisterRequest;

public interface AuthGrpcMapper <T extends BaseUserModel> {
    T fromRegisterDtoToDomain(RegisterRequest requestDto);
}
