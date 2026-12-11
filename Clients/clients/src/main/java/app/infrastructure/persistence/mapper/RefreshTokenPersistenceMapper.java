package app.infrastructure.persistence.mapper;

import app.infrastructure.persistence.entity.RefreshTokenEntity;

import app.domain.model.RefreshToken;
import app.infrastructure.persistence.mapper.config.PersistenceMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;



@Mapper(config = PersistenceMapperConfig.class)
public interface RefreshTokenPersistenceMapper extends BasePersistenceMapper<RefreshToken, RefreshTokenEntity> {

    @Mapping(target = "userId", source = "subject")
    @Mapping(target = "userRole", source = "role")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "id", source = "jti")
    @Mapping(target = "hashedToken", source = "token")
    @Mapping(target = "version", ignore = true)
    RefreshTokenEntity toEntity(RefreshToken domain);

    @Override
    @Mapping(target = "subject", source = "userId")
    @Mapping(target = "role", source = "userRole")
    @Mapping(target = "token", ignore = true)
    @Mapping(target = "jti", source = "id")
    RefreshToken toDomain(RefreshTokenEntity entity);
}