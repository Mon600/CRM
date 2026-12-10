package app.infrastructure.persistence.mapper;

import app.infrastructure.persistence.entity.base.UserEntityInterface;
import app.domain.model.base.BaseUserModel;
import org.mapstruct.Mapping;

/**
 * Mapper Domain <-> DataLayer
 * @param <D> domain data layer model
 * @param <E> entity model
 */

public interface BaseUserPersistenceMapper<
        D extends BaseUserModel,
        E extends UserEntityInterface
        > extends BasePersistenceMapper<D, E> {
    @Mapping(source = "name", target = "firstName")
    @Mapping(source = "surname", target = "lastName")
    E toEntity(D domain);

    @Mapping(source = "firstName", target = "name")
    @Mapping(source = "lastName", target = "surname")
    D toDomain(E entity);
}