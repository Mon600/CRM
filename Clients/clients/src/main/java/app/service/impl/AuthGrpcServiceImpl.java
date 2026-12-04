package app.service.impl;

import app.domain.service.impl.AuthService;
import app.domain.service.impl.ClientService;
import app.generated.*;
import app.infrastructure.mapper.grpc.AuthGrpcMapper;
import app.infrastructure.mapper.grpc.ClientGrpcMapper;
import app.util.ContextHelper;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;


@GrpcService
@AllArgsConstructor
public class AuthGrpcServiceImpl extends ClientAuthServiceGrpc.ClientAuthServiceImplBase {
    private final ClientService clientService;
    private final AuthService authService;
    private final ClientGrpcMapper clientGrpcMapper;
    private final AuthGrpcMapper authGrpcMapper;

    @Override
    public void register(RegisterRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        ClientDataResponse clientResponse = clientGrpcMapper.toProto(
            clientService.register(
                authGrpcMapper.fromRegisterDtoToDomain(request),
                request.getPassword())
        );

        String accessToken = authService.generateAccessToken(
                clientResponse.getUserData().getId(),
                clientResponse.getUserData().getRole()
        );
        String refreshToken = authService.generateRefreshToken(
                clientResponse.getUserData().getId()
        );

        responseObserver.onNext(
            authGrpcMapper.ToTokenPairResponse(accessToken, refreshToken)
        );
        responseObserver.onCompleted();
    }

    @Override
    public void login(LoginRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        ClientDataResponse clientResponse = clientGrpcMapper.toProto(
            clientService.getProtected(
                request.getEmail(),
                request.getPassword()
            )
        );

        String accessToken = authService.generateAccessToken(
                clientResponse.getUserData().getId(),
                clientResponse.getUserData().getRole()
        );
        String refreshToken = authService.generateRefreshToken(
                clientResponse.getUserData().getId()
        );

        responseObserver.onNext(
            authGrpcMapper.ToTokenPairResponse(
                accessToken,
                refreshToken
            )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void changePassword(ChangePasswordRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        ClientDataResponse clientResponse = clientGrpcMapper.toProto(
            clientService.changePassword(
                uuid,
                request.getOldPassword(),
                request.getNewPassword()
            )
        );

        String accessToken = authService.generateAccessToken(
                clientResponse.getUserData().getId(),
                clientResponse.getUserData().getRole()
        );
        String refreshToken = authService.generateRefreshToken(
                clientResponse.getUserData().getId()
        );

        responseObserver.onNext(
                authGrpcMapper.ToTokenPairResponse(accessToken, refreshToken)
        );
        responseObserver.onCompleted();
    }

    @Override
    public void resetPassword(ResetPasswordRequest request, StreamObserver<ResetPasswordResponse> responseObserver) {
        responseObserver.onNext(null);
        responseObserver.onCompleted();
    }

    public void validateToken(TokenMessage message, StreamObserver<isValidTokenResponse> responseObserver) {
        responseObserver.onNext(
            authGrpcMapper.toValidTokenResponse(
                authService.validateAccessToken(
                    message.getToken()
                )
            )
        );
        responseObserver.onCompleted();
    }

    public void refreshToken(TokenMessage request, StreamObserver<TokenPairResponse> responseObserver) {
        boolean isValidRefresh = authService.validateRefreshToken(request.getToken());
        if (isValidRefresh) {

            String userId = authService.getSubject(request.getToken());
            ClientDataResponse clientResponse = clientGrpcMapper.toProto(
                clientService.get(UUID.fromString(userId))
            );

            String accessToken = authService.generateAccessToken(
                    clientResponse.getUserData().getId(),
                    clientResponse.getUserData().getRole()
            );

            responseObserver.onNext(
                authGrpcMapper.ToTokenPairResponse(
                    accessToken,
                    request.getToken())
            );
        }
        responseObserver.onCompleted();
    }
}

