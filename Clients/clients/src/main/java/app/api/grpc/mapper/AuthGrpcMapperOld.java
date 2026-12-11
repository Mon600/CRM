package app.api.grpc.mapper;

import app.domain.model.base.BaseUserModel;
import app.generated.RegisterRequest;

public interface AuthGrpcMapperOld<T extends BaseUserModel> {
    T fromRegisterDtoToDomain(RegisterRequest requestDto);
}