package app.grpc.service.impl.common;

import app.domain.model.AccessToken;
import app.domain.model.RefreshToken;
import app.domain.model.base.BaseUserModel;
import app.domain.service.PasswordService;
import app.domain.service.TokenService;
import app.domain.service.UserService;
import app.generated.*;
import app.infrastructure.mapper.grpc.AuthGrpcMapper;
import app.infrastructure.mapper.grpc.TokenGrpcMapper;
import app.util.ContextHelper;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class AuthGrpcDelegate<T extends BaseUserModel> {
    private final UserService<T, UUID> userService;
    private final PasswordService passwordService;
    private final TokenService<AccessToken, UUID> accessTokenService;
    private final TokenService<RefreshToken, UUID> refreshTokenService;
    private final AuthGrpcMapper<T> authGrpcMapper;
    private final TokenGrpcMapper tokenGrpcMapper;

    public void register(RegisterRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        T user = userService.register(
                authGrpcMapper.fromRegisterDtoToDomain(request),
                request.getPassword()
        );
        issueToken(user, responseObserver);
        responseObserver.onCompleted();
    }

    public void login(LoginRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        T user = userService.getProtected(request.getEmail(), request.getPassword());
        issueToken(user, responseObserver);
        responseObserver.onCompleted();
    }

    public void changePassword(ChangePasswordRequest request, StreamObserver<TokenPairResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        T user = userService.changePassword(uuid, request.getOldPassword(), request.getNewPassword());
        issueToken(user, responseObserver);
        responseObserver.onCompleted();
    }

    public void getResetPasswordToken(ResetTokenRequest request, StreamObserver<ResetTokenMessage> responseObserver) {
        String token = passwordService.generateResetToken(request.getEmail());
        responseObserver.onNext(ResetTokenMessage.newBuilder().setResetToken(token).build());
        responseObserver.onCompleted();
    }

    public void resetPassword(ResetPasswordMessage message, StreamObserver<ResetPasswordResponse> responseObserver) {
        passwordService.resetPassword(message.getResetToken(), message.getNewPassword());
        responseObserver.onNext(ResetPasswordResponse.newBuilder().setMessage("Пароль успешно изменен").build());
        responseObserver.onCompleted();
    }

    private void issueToken(T user, StreamObserver<TokenPairResponse> responseObserver) {
        AccessToken accessToken = accessTokenService.generateToken(user.getId(), user.getRole());
        RefreshToken refreshToken = refreshTokenService.generateToken(user.getId(), user.getRole());

        responseObserver.onNext(
                tokenGrpcMapper.ToTokenPairResponse(accessToken.getToken(), refreshToken.getToken())
        );
    }
}
