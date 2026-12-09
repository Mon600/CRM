package app.grpc.service.impl.client;

import app.domain.model.Client;
import app.domain.service.impl.client.ClientPasswordService;
import app.domain.service.impl.common.AccessTokenServiceImpl;
import app.domain.service.impl.client.ClientService;
import app.domain.service.impl.common.RefreshTokenServiceImpl;
import app.generated.*;
import app.grpc.service.impl.common.AuthGrpcDelegate;
import app.infrastructure.mapper.grpc.ClientAuthGrpcMapper;
import app.infrastructure.mapper.grpc.TokenGrpcMapper;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;


@GrpcService
public class ClientAuthGrpcServiceImpl extends ClientAuthServiceGrpc.ClientAuthServiceImplBase {
    private final AuthGrpcDelegate<Client> delegate;

    public ClientAuthGrpcServiceImpl(
            ClientService clientService,
            ClientPasswordService passwordService,
            AccessTokenServiceImpl accessTokenService,
            RefreshTokenServiceImpl refreshTokenService,
            ClientAuthGrpcMapper authGrpcMapper,
            TokenGrpcMapper tokenGrpcMapper
    ) {
        this.delegate = new AuthGrpcDelegate<>(
                clientService, passwordService, accessTokenService,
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

