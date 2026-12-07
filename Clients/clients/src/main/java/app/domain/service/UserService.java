package app.domain.service;
import app.domain.exceptions.NotFoundException;
import app.domain.model.base.BaseUserModel;

import java.io.Serializable;


public interface UserService<T extends BaseUserModel, ID extends Serializable> {

    T register(T user, String rawPassword);

    T get(ID id);

    T getProtected(String email, String password);

    T getByEmail(String email);

    T edit(ID id, T user);

    T changePassword(ID id, String rawOldPassword, String rawNewPassword);

    T delete(ID id) throws NotFoundException;
}
