package app.domain.port.security;

public interface PasswordHasher {
    Boolean validatePassword(String rawPassword, String hashedPassword);

    String hashPassword(String password);
}