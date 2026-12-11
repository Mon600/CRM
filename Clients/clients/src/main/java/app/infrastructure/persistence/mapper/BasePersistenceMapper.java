package app.infrastructure.persistence.mapper;


import org.mapstruct.MappingTarget;

/**
 * Mapper Domain <-> DataLayer
 * @param <D> domain data layer model
 * @param <E> entity model
 */
public interface BasePersistenceMapper<D, E> {

    E toEntity(D domain);

    D toDomain(E entity);

    void updateEntity(D domain, @MappingTarget E entity);
}