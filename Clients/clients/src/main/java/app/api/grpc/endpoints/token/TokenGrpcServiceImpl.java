package app.api.grpc.endpoints.token;

import app.api.grpc.mapper.TokenGrpcMapper;
import app.api.grpc.support.ContextHelper;
import app.domain.model.AccessToken;
import app.domain.service.impl.auth.AuthService;
import app.generated.*;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@AllArgsConstructor
public class TokenGrpcServiceImpl extends TokenServiceGrpc.TokenServiceImplBase {
    private final AuthService authService;
    private final TokenGrpcMapper tokenGrpcMapper;

    @Override
    public void validateToken(TokenRequest message, StreamObserver<isValidTokenResponse> responseObserver) {
        String accessToken = ContextHelper.getAccessTokenFromContext();
        responseObserver.onNext(
                tokenGrpcMapper.toValidTokenResponse(
                        authService.validateTokenPair(accessToken, message.getToken()
                        )
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void refreshToken(TokenRequest message, StreamObserver<TokenPairResponse> responseObserver) {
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
    public void logout(TokenRequest message, StreamObserver<LogoutResponse> responseObserver) {
        String accessToken = ContextHelper.getAccessTokenFromContext();
        authService.deleteTokens(accessToken, message.getToken());
        responseObserver.onNext(LogoutResponse.newBuilder().setLogoutStatus(true).build());
        responseObserver.onCompleted();
    }
}