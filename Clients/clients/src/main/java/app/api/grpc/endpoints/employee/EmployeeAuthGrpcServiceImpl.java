package app.api.grpc.endpoints.employee;


import app.api.grpc.mapper.AuthGrpcMapper;
import app.api.grpc.support.ContextHelper;
import app.application.cases.auth.base.UserAuthCases;
import app.application.cases.token.results.TokenPair;
import app.domain.model.Employee;
import app.generated.*;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;


@GrpcService
@RequiredArgsConstructor
public class EmployeeAuthGrpcServiceImpl extends EmployeeAuthServiceGrpc.EmployeeAuthServiceImplBase {
    private final UserAuthCases<Employee> authCases;
    private final AuthGrpcMapper mapper;

    @Override
    public void register(RegisterRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        TokenPair tokens = authCases.register(mapper.fromRegisterDtoToDomain(request));
        responseObserver.onNext(mapper.fromTokenDtoToTokenResponse(tokens));
        responseObserver.onCompleted();
    }

    @Override
    public void login(LoginRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        TokenPair tokens = authCases.login(mapper.fromLoginDtoToDomain(request));
        responseObserver.onNext(mapper.fromTokenDtoToTokenResponse(tokens));
        responseObserver.onCompleted();
    }

    @Override
    public void changePassword(ChangePasswordRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        TokenPair tokens = authCases.changePassword(mapper.fromChangePasswordDtoToDomain(uuid, request));
        responseObserver.onNext(
                mapper.fromTokenDtoToTokenResponse(tokens)
        );
        responseObserver.onCompleted();
    }

    @Override
    public void getResetPasswordToken(ResetTokenRequest request, StreamObserver<ResetTokenResponse> responseObserver) {
        authCases.getResetToken(mapper.fromResetTokenDtoToDomain(request));
        responseObserver.onNext(
                ResetTokenResponse.newBuilder()
                        .setMessage("Письмо отправлено.").build()
        );
        responseObserver.onCompleted();
    }

    @Override
    public void resetPassword(ResetPasswordRequest message, StreamObserver<ResetPasswordResponse> responseObserver) {
        authCases.resetPassword(mapper.fromResetPasswordDtoToDomain(message));
        responseObserver.onNext(
                ResetPasswordResponse.newBuilder()
                        .setMessage("Пароль изменен.").build()
        );
        responseObserver.onCompleted();
    }
}