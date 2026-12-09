package app.interceptor;

import app.domain.model.AccessToken;
import app.domain.service.TokenService;
import app.security.properties.AuthProperties;
import io.grpc.*;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.springframework.grpc.server.GlobalServerInterceptor;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.Set;
import java.util.UUID;

@Component
@GlobalServerInterceptor
public class AuthInterceptor implements ServerInterceptor {
    public static final Context.Key<String> USER_ID_CONTEXT_KEY = Context.key("userId");
    public static final Context.Key<String> ACCESS_TOKEN_CONTEXT_KEY = Context.key("accessToken");
    private static final Metadata.Key<String> AUTHORIZATION_METADATA_KEY = Metadata.Key.of("authorization",
            Metadata.ASCII_STRING_MARSHALLER);
    private final AntPathMatcher pathMatcher = new AntPathMatcher();
    private final AuthProperties authProperties;
    private final TokenService<AccessToken, UUID> tokenService;

    public AuthInterceptor(AuthProperties authProperties, TokenService<AccessToken, UUID> tokenService) {
        this.authProperties = authProperties;
        this.tokenService = tokenService;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
                                                                 Metadata headers,
                                                                 ServerCallHandler<ReqT, RespT> next) {
        Set<String> publicMethods = authProperties.getPublicMethods();
        String fullMethodName = call.getMethodDescriptor().getFullMethodName();
        boolean isPublic = publicMethods.stream()
                .anyMatch(pattern -> pathMatcher.match(pattern, fullMethodName));

        if (isPublic) {
            return next.startCall(call, headers);
        }
        String authorization = headers.get(AUTHORIZATION_METADATA_KEY);
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            call.close(
                    Status.UNAUTHENTICATED.withDescription("Invalid token"),
                    new Metadata()
            );
            return new ServerCall.Listener<ReqT>() {};
        }
        String token = authorization.substring(7);
        if (token.isBlank()) {
            call.close(
                    Status.UNAUTHENTICATED.withDescription("Invalid token"),
                    new Metadata()
            );
            return new ServerCall.Listener<ReqT>() {};
        }
        try {
            boolean validToken = tokenService.validateToken(token);
            if (!validToken) {
                call.close(
                        Status.UNAUTHENTICATED.withDescription("Invalid token"),
                        new Metadata()
                );
            }
            Claims claims = tokenService.getClaims(token);
            String userId = tokenService.getSubject(claims);
            Context ctx = Context.current()
                    .withValue(USER_ID_CONTEXT_KEY, userId)
                    .withValue(ACCESS_TOKEN_CONTEXT_KEY, token);

            return Contexts.interceptCall(ctx, call, headers, next);
        } catch (JwtException | IllegalArgumentException e) {
            call.close(
                    Status.UNAUTHENTICATED.withDescription("Invalid token"),
                    new Metadata()
            );
            return new ServerCall.Listener<ReqT>() {};
        } catch (Exception e) {
            call.close(
                    Status.INTERNAL.withDescription("Internal server error"),
                    new Metadata()
            );
            return new ServerCall.Listener<ReqT>() {};
        }
    }
}
