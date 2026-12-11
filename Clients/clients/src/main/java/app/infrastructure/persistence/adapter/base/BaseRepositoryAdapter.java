package app.infrastructure.persistence.adapter.base;

import app.domain.exceptions.NotFoundException;
import app.domain.model.base.BaseModel;
import app.domain.port.repository.base.BaseRepository;
import app.infrastructure.persistence.entity.base.BaseEntity;
import app.infrastructure.persistence.mapper.BasePersistenceMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;


/**
 * Base adapter Datalayer <-> Domain
 * D - Domain model
 * ID - identification type
 * E - EntityType
 * M - Mapper class/interface
 * R - Repository class/interface
 * */

public class BaseRepositoryAdapter <
        D extends BaseModel,
        E extends BaseEntity,
        M extends BasePersistenceMapper<D, E>,
        R extends JpaRepository<E, UUID>> implements BaseRepository<D> {
    protected final R repository;
    protected final M mapper;

    public BaseRepositoryAdapter(R repository, M mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public D save(D model) {
        E entity;
        if (model.getId() != null) {
            entity = repository.findById(model.getId())
                    .orElseThrow(() -> new NotFoundException("Entity with id " + model.getId() + " not found"));
            mapper.updateEntity(model, entity);
        } else {
            entity = mapper.toEntity(model);
        }
        E savedEntity = repository.saveAndFlush(entity);
        return mapper.toDomain(savedEntity);
    }

    public D saveAndFlush(D model) {
        E entity;
        if (model.getId() != null) {
            entity = repository.findById(model.getId())
                    .orElseThrow(() -> new NotFoundException("Entity with id " + model.getId() + " not found"));
            mapper.updateEntity(model, entity);
        } else {
            entity = mapper.toEntity(model);
        }
        E savedEntity = repository.saveAndFlush(entity);
        return mapper.toDomain(savedEntity);
    }

    public Optional<D> getById(UUID id) {
        Optional<E> entity = repository.findById(id);
        return entity.map(mapper::toDomain);
    }


    public D update(D model) {
        E entity = repository.findById(model.getId())
                .orElseThrow(() -> new NotFoundException("Entity with id " + model.getId() + " not found"));
        mapper.updateEntity(model, entity);
        E savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    public void delete(D model) {
        E entity = mapper.toEntity(model);
        repository.delete(entity);
    }
}