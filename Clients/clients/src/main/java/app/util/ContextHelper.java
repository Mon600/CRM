package app.util;

import app.interceptor.AuthInterceptor;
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

    public static String getRoleFromContext() {
        String role = AuthInterceptor.ROLE_CONTEXT_KEY.get();
        if (role == null) {
            throw new IllegalStateException("Invalid token");
        }
        return role;
    }
}