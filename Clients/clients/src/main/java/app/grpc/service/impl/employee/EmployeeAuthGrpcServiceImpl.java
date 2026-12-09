package app.grpc.service.impl.employee;


import app.domain.model.Employee;

import app.domain.service.impl.common.AccessTokenServiceImpl;
import app.domain.service.impl.employee.EmployeePasswordService;
import app.domain.service.impl.employee.EmployeeService;
import app.domain.service.impl.common.RefreshTokenServiceImpl;
import app.generated.*;
import app.grpc.service.impl.common.AuthGrpcDelegate;

import app.infrastructure.mapper.grpc.EmployeeAuthGrpcMapper;
import app.infrastructure.mapper.grpc.TokenGrpcMapper;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;


@GrpcService
public class EmployeeAuthGrpcServiceImpl extends EmployeeAuthServiceGrpc.EmployeeAuthServiceImplBase {
    private final AuthGrpcDelegate<Employee> delegate;

    public EmployeeAuthGrpcServiceImpl(
            EmployeeService employeeService,
            EmployeePasswordService passwordService,
            AccessTokenServiceImpl accessTokenService,
            RefreshTokenServiceImpl refreshTokenService,
            EmployeeAuthGrpcMapper authGrpcMapper,
            TokenGrpcMapper tokenGrpcMapper
    ) {
        this.delegate = new AuthGrpcDelegate<>(
                employeeService, passwordService, accessTokenService,
                refreshTokenService, authGrpcMapper, tokenGrpcMapper
        );
    }

    @Override
    public void register(RegisterRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        delegate.register(request, responseObserver);
    }

    @Override
    public void login(LoginRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        delegate.login(request, responseObserver);
    }

    @Override
    public void changePassword(ChangePasswordRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        delegate.changePassword(request, responseObserver);
    }

    @Override
    public void getResetPasswordToken(ResetTokenRequest request, StreamObserver<ResetTokenMessage> responseObserver) {
        delegate.getResetPasswordToken(request, responseObserver);
    }

    @Override
    public void resetPassword(ResetPasswordMessage message, StreamObserver<ResetPasswordResponse> responseObserver) {
        delegate.resetPassword(message, responseObserver);
    }
}
