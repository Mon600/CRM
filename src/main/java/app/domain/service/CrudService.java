package app.domain.service;

import app.domain.model.BaseModel;

import java.util.UUID;

public interface CrudService<T extends BaseModel> {
    public UUID add(T obj);

    public T get(UUID uuid);

    public T edit(UUID uuid, T obj);

    public T delete(UUID uuid);
}
