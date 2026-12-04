package app.interceptor;

import app.domain.service.TokenService;
import app.domain.service.impl.AccessTokenServiceImpl;
import app.security.properties.AuthProperties;
import io.grpc.*;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.springframework.grpc.server.GlobalServerInterceptor;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@GlobalServerInterceptor
public class AuthInterceptor implements ServerInterceptor {
    public static final Context.Key<String> USER_ID_CONTEXT_KEY = Context.key("userId");
    public static final Context.Key<String> ROLE_CONTEXT_KEY = Context.key("role");
    private static final Metadata.Key<String> AUTHORIZATION_METADATA_KEY = Metadata.Key.of("authorization",
            Metadata.ASCII_STRING_MARSHALLER);
    private final AuthProperties authProperties;
    private final AccessTokenServiceImpl tokenService;

    public AuthInterceptor(AuthProperties authProperties, AccessTokenServiceImpl tokenService) {
        this.authProperties = authProperties;
        this.tokenService = tokenService;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
                                                                 Metadata headers,
                                                                 ServerCallHandler<ReqT, RespT> next) {
        Set<String> publicMethods = authProperties.getPublicMethods();
        if (publicMethods.contains(call.getMethodDescriptor().getFullMethodName())) {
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
            Claims claims = tokenService.getClaims(token);
            String userId = tokenService.getSubject(claims);
            String role = tokenService.getRole(claims).toString();
            Context ctx = Context.current()
                    .withValue(USER_ID_CONTEXT_KEY, userId)
                    .withValue(ROLE_CONTEXT_KEY, role);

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
