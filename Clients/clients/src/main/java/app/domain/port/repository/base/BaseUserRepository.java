package app.domain.port.repository.base;

import app.domain.model.base.BaseUserModel;

import java.util.Optional;

public interface BaseUserRepository<T extends BaseUserModel>  extends BaseRepository<T> {
    Optional<T> getByEmail(String email);
}
