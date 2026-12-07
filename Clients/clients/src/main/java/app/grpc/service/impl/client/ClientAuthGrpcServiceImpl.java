package app.grpc.service.impl.client;

import app.domain.model.AccessToken;
import app.domain.model.Client;
import app.domain.model.RefreshToken;
import app.domain.service.impl.AccessTokenServiceImpl;
import app.domain.service.impl.AuthService;
import app.domain.service.impl.ClientService;
import app.domain.service.impl.RefreshTokenServiceImpl;
import app.generated.*;
import app.infrastructure.mapper.grpc.ClientAuthGrpcMapper;
import app.infrastructure.mapper.grpc.TokenGrpcMapper;
import app.util.ContextHelper;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;


@GrpcService
@AllArgsConstructor
public class ClientAuthGrpcServiceImpl extends ClientAuthServiceGrpc.ClientAuthServiceImplBase {
    private final ClientService clientService;
    private final AccessTokenServiceImpl accessTokenService;
    private final RefreshTokenServiceImpl refreshTokenService;
    private final AuthService authService;
    private final ClientAuthGrpcMapper authGrpcMapper;
    private final TokenGrpcMapper tokenGrpcMapper;

    @Override
    public void register(RegisterRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        Client client = clientService.register(
                authGrpcMapper.fromRegisterDtoToDomain(request),
                request.getPassword()
        );
        issueToken(client, responseObserver);
        responseObserver.onCompleted();
    }

    @Override
    public void login(LoginRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        Client client = clientService.getProtected(
                request.getEmail(),
                request.getPassword()
            );

        issueToken(client, responseObserver);
        responseObserver.onCompleted();
    }

    @Override
    public void changePassword(ChangePasswordRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        Client client = clientService.changePassword(
                uuid,
                request.getOldPassword(),
                request.getNewPassword()
            );
        issueToken(client, responseObserver);
        responseObserver.onCompleted();
    }

    @Override
    public void resetPassword(ResetPasswordRequest request, StreamObserver<ResetPasswordResponse> responseObserver) {
        responseObserver.onNext(null);
        responseObserver.onCompleted();
    }


    private void issueToken(Client client, StreamObserver<TokenPairResponse> responseObserver) {
        AccessToken accessToken = accessTokenService.generateToken(client.getId(), client.getRole());
        RefreshToken refreshToken = refreshTokenService.generateToken(client.getId(), client.getRole());

        responseObserver.onNext(
                tokenGrpcMapper.ToTokenPairResponse(accessToken.getRawToken(), refreshToken.getRawToken())
        );
    }
}

