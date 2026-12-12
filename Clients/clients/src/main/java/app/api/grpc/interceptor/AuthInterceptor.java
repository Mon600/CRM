package app.api.grpc.interceptor;

import app.api.grpc.interceptor.properties.AuthProperties;
import app.api.grpc.interceptor.properties.RbacProperties;
import app.domain.model.AccessToken;
import app.domain.service.base.TokenService;
import io.grpc.*;
import io.jsonwebtoken.JwtException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.grpc.server.GlobalServerInterceptor;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.Set;

@Component
@GlobalServerInterceptor
@Order(1)
@Slf4j
public class AuthInterceptor implements ServerInterceptor {
    public static final Context.Key<String> USER_ID_CONTEXT_KEY = Context.key("userId");
    public static final Context.Key<String> ACCESS_TOKEN_CONTEXT_KEY = Context.key("accessToken");
    private static final Metadata.Key<String> AUTHORIZATION_METADATA_KEY = Metadata.Key.of("authorization",
            Metadata.ASCII_STRING_MARSHALLER);
    private final AntPathMatcher pathMatcher = new AntPathMatcher();
    private final AuthProperties authProperties;
    private final RbacProperties rbacProperties;
    private final TokenService<AccessToken> tokenService;

    public AuthInterceptor(RbacProperties rbacProperties,AuthProperties authProperties, TokenService<AccessToken> tokenService) {
        this.rbacProperties = rbacProperties;
        this.authProperties = authProperties;
        this.tokenService = tokenService;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
                                                                 Metadata headers,
                                                                 ServerCallHandler<ReqT, RespT> next) {
        Set<String> rbacPropertiesEmployeesOnlyMethods = rbacProperties.getEmployeesOnlyMethods();
        Set<String> publicMethods = authProperties.getPublicMethods();
        String fullMethodName = call.getMethodDescriptor().getFullMethodName();
        boolean isPublic = publicMethods.stream()
                .anyMatch(pattern -> pathMatcher.match(pattern, fullMethodName));
        boolean isEmployeeMethod = rbacPropertiesEmployeesOnlyMethods.stream()
                .anyMatch(pattern -> pathMatcher.match(pattern, fullMethodName));

        if (isPublic && !isEmployeeMethod) {
            return next.startCall(call, headers);
        }
        String authorization = headers.get(AUTHORIZATION_METADATA_KEY);
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            return abortCall(call, Status.UNAUTHENTICATED, "Invalid token");
        }
        String token = authorization.substring(7);
        if (token.isBlank()) {
            return abortCall(call, Status.UNAUTHENTICATED, "Invalid token");
        }
        try {
            boolean validToken = tokenService.validateToken(token);
            if (!validToken) {
                return abortCall(call, Status.UNAUTHENTICATED, "Invalid token");
            };
            String userId = tokenService.getSubject(token);
            Context ctx = Context.current()
                    .withValue(USER_ID_CONTEXT_KEY, userId)
                    .withValue(ACCESS_TOKEN_CONTEXT_KEY, token);
            String role = tokenService.getRole(token).toString();
            if (isEmployeeMethod) {
                return switch (role) {
                    case "EMPLOYEE", "ADMIN" -> Contexts.interceptCall(ctx, call, headers, next);
                    default -> abortCall(call, Status.PERMISSION_DENIED, "Forbidden");
                };
            }
            return Contexts.interceptCall(ctx, call, headers, next);
        } catch (JwtException | IllegalArgumentException | NullPointerException e) {
            return abortCall(call, Status.UNAUTHENTICATED, "Invalid token");
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return abortCall(call, Status.INTERNAL, "Internal server error");
        }
    }

    private <ReqT, RespT> ServerCall.Listener<ReqT> abortCall(ServerCall<ReqT, RespT> call,
                                                              Status status,
                                                              String description) {
        call.close(status.withDescription(description), new Metadata());
        return new ServerCall.Listener<>() {
        };
    }
}