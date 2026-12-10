package app.api.grpc.endpoints.token;

import app.domain.model.AccessToken;
import app.domain.service.impl.common.AccessTokenServiceImpl;
import app.domain.service.impl.auth.AuthService;
import app.generated.*;
import app.api.grpc.mapper.TokenGrpcMapper;
import app.api.grpc.support.ContextHelper;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@AllArgsConstructor
public class TokenGrpcServiceImpl extends TokenServiceGrpc.TokenServiceImplBase {
    private final AccessTokenServiceImpl accessTokenService;
    private final AuthService authService;
    private final TokenGrpcMapper tokenGrpcMapper;

    @Override
    public void validateToken(TokenMessage message, StreamObserver<isValidTokenResponse> responseObserver) {
        responseObserver.onNext(
                tokenGrpcMapper.toValidTokenResponse(
                        accessTokenService.validateToken(message.getToken()
                        )
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void refreshToken(TokenMessage message, StreamObserver<TokenPairResponse> responseObserver) {
        String refreshToken = message.getToken();
        AccessToken accessToken = authService.generateAccessByRefreshToken(refreshToken);
        responseObserver.onNext(
                tokenGrpcMapper.ToTokenPairResponse(
                        accessToken.getToken(),
                        refreshToken
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void logout(TokenMessage message, StreamObserver<LogoutResponse> responseObserver) {
        String accessToken = ContextHelper.getAccessTokenFromContext();
        System.out.println(accessToken);
        authService.deleteToken(accessToken, message.getToken());
        responseObserver.onNext(LogoutResponse.newBuilder().setLogoutStatus(true).build());
        responseObserver.onCompleted();
    }
}