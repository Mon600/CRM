package app.domain.repository.base;

import app.domain.model.base.BaseModel;


import java.io.Serializable;
import java.util.Optional;

public interface BaseRepository<T, ID extends Serializable> {
    Optional<T> getById(ID id);

    T save(T model);

    T saveAndFlush(T model);

    T update(T model);

    void delete(T model);
}
