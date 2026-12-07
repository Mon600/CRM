package app.infrastructure.adapter.persistence.base;

import app.datalayer.interfaces.BaseEntityInterface;
import app.domain.model.base.BaseModel;
import app.domain.repository.base.BaseRepository;
import app.infrastructure.mapper.data.BasePersistenceMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;
import java.util.Optional;


/**
 * Base adapter Datalayer <-> Domain
 * D - Domain model
 * ID - identification type
 * E - EntityType
 * M - Mapper class/interface
 * R - Repository class/interface
 * */

public class BaseRepositoryAdapter <
        D,
        ID extends Serializable,
        E extends BaseEntityInterface<ID>,
        M extends BasePersistenceMapper<D, E>,
        R extends JpaRepository<E, ID>> implements BaseRepository<D, ID> {
    protected final R repository;
    protected final M mapper;

    public BaseRepositoryAdapter(R repository, M mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public D save(D model) {
        E entity = mapper.toEntity(model);
        E savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    public D saveAndFlush(D model) {
        E entity = mapper.toEntity(model);
        E savedEntity = repository.saveAndFlush(entity);
        return mapper.toDomain(savedEntity);
    }

    public Optional<D> getById(ID id) {
        Optional<E> entity = repository.findById(id);
        return entity.map(mapper::toDomain);
    }


    public D update(D model) {
        E entity = mapper.toEntity(model);
        E savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    public void delete(D model) {
        E entity = mapper.toEntity(model);
        repository.delete(entity);
    }

}
