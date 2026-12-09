package app.interceptor;

import app.domain.model.AccessToken;
import app.domain.service.TokenService;
import app.security.properties.AuthProperties;
import app.security.properties.RbacProperties;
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
public class RoleInterceptor implements ServerInterceptor {
    private static final Metadata.Key<String> AUTHORIZATION_METADATA_KEY = Metadata.Key.of("authorization",
            Metadata.ASCII_STRING_MARSHALLER);
    private final AntPathMatcher pathMatcher = new AntPathMatcher();
    private final RbacProperties rbacProperties;
    private final TokenService<AccessToken, UUID> tokenService;

    public RoleInterceptor(RbacProperties rbacProperties, TokenService<AccessToken, UUID> tokenService) {
        this.rbacProperties = rbacProperties;
        this.tokenService = tokenService;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
                                                                 Metadata headers,
                                                                 ServerCallHandler<ReqT, RespT> next) {
        Set<String> rbacPropertiesEmployeesOnlyMethods = rbacProperties.getEmployeesOnlyMethods();
        String fullMethodName = call.getMethodDescriptor().getFullMethodName();
        boolean isEmployeeMethod = rbacPropertiesEmployeesOnlyMethods.stream()
                .anyMatch(pattern -> pathMatcher.match(pattern, fullMethodName));

        if (!isEmployeeMethod) {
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
            String role = tokenService.getRole(claims).toString();
            return switch (role) {
                case "EMPLOYEE", "ADMIN" -> next.startCall(call, headers);
                default -> {
                    call.close(
                            Status.UNAVAILABLE.withDescription("Forbidden"),
                            new Metadata()
                    );
                    yield new ServerCall.Listener<ReqT>() {
                    };
                }
            };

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
