package app.api.grpc.support;

import app.api.grpc.interceptor.AuthInterceptor;
import java.util.UUID;

public class ContextHelper {

    private ContextHelper() {}

    public static UUID getUserIdFromContext() {
        String userId = AuthInterceptor.USER_ID_CONTEXT_KEY.get();
        try {
            return UUID.fromString(userId);
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Invalid token");
        }
    }

    public static String getAccessTokenFromContext() {
        String token = AuthInterceptor.ACCESS_TOKEN_CONTEXT_KEY.get();
        try {
            return token;
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Invalid token");
        }
    }

}