package app.domain.port.repository.base;


import java.util.Optional;
import java.util.UUID;

public interface BaseRepository<T> {
    Optional<T> getById(UUID id);

    T save(T model);

    T saveAndFlush(T model);

    T update(T model);

    void delete(T model);
}
