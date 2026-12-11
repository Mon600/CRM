package app.infrastructure.persistence.mapper;

import app.domain.model.base.BaseUserModel;
import app.infrastructure.persistence.entity.base.UserEntity;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * Mapper Domain <-> DataLayer
 * @param <D> domain data layer model
 * @param <E> entity model
 */

public interface BaseUserPersistenceMapper<
        D extends BaseUserModel,
        E extends UserEntity
        > extends BasePersistenceMapper<D, E> {
    @Mapping(source = "name", target = "firstName")
    @Mapping(source = "surname", target = "lastName")
    @Mapping(target = "version", ignore = true)
    E toEntity(D domain);

    @Mapping(source = "firstName", target = "name")
    @Mapping(source = "lastName", target = "surname")
    D toDomain(E entity);

    @Mapping(source = "name", target = "firstName")
    @Mapping(source = "surname", target = "lastName")
    @Mapping(target = "version", ignore = true)      // Сохраняем существующую версию для Hibernate
    @Mapping(target = "id", ignore = true)           // ID уже есть у целевого объекта
    @Mapping(target = "createdAt", ignore = true)    // Не перезаписываем дату создания
    @Mapping(target = "updatedAt", ignore = true)    // Пусть это сделает @UpdateTimestamp в Entity
    void updateEntity(D domain, @MappingTarget E entity);
}