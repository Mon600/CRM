package app.infrastructure.adapter.persistence.base;

import app.datalayer.interfaces.UserEntityInterface;
import app.datalayer.repository.EmailSearchableRepository;
import app.domain.model.base.BaseUserModel;
import app.domain.repository.base.BaseUserRepository;
import app.infrastructure.mapper.data.BaseUserPersistenceMapper;

import java.io.Serializable;
import java.util.Optional;

/**
 * Adapter for users Datalayer <-> Domain
 * D - Domain model
 * ID - identification type
 * E - EntityType
 * M - Mapper class/interface
 * R - Repository class/interface
 * */

public abstract class BaseUserRepositoryAdapter<
        D extends BaseUserModel,
        ID extends Serializable,
        E extends UserEntityInterface<ID>,
        M extends BaseUserPersistenceMapper<D, E>,
        R extends EmailSearchableRepository<E, ID>>
        extends BaseRepositoryAdapter<D, ID, E, M, R>
        implements BaseUserRepository<D, ID> {


    public BaseUserRepositoryAdapter(R repository, M mapper) {
        super(repository, mapper);
    }

    public Optional<D> getByEmail(String email) {
        Optional<E> entity = repository.findByEmail(email);
        return entity.map(mapper::toDomain);
    }
}
