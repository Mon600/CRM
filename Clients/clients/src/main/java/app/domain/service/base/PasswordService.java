package app.domain.service.base;

import app.domain.model.base.BaseUserModel;

public interface PasswordService<T extends BaseUserModel> {
    String encode(String rawPassword);

    Boolean validate(String rawPassword, String hashedPassword);

    T getUserByToken(String token);

    void resetPassword(T user, String token);

     String generateResetToken(String email);

}