package app.domain.repository.base;

import app.domain.model.base.BaseUserModel;

import java.io.Serializable;
import java.util.Optional;

public interface BaseUserRepository<T extends BaseUserModel, ID extends Serializable>  extends BaseRepository<T,ID> {
    Optional<T> getByEmail(String email);
}
