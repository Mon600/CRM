package app.domain.service;

public interface PasswordService {
    String encode(String rawPassword);

    Boolean validate(String rawPassword, String hashedPassword);

    String generateResetToken(String email);

    void resetPassword(String token, String newPassword);
}
