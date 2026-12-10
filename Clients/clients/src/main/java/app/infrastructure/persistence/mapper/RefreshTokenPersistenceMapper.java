package app.infrastructure.persistence.mapper;

import app.infrastructure.persistence.entity.RefreshTokenEntity;

import app.domain.model.RefreshToken;
import app.infrastructure.persistence.mapper.config.PersistenceMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;



@Mapper(config = PersistenceMapperConfig.class)
public interface RefreshTokenPersistenceMapper extends BasePersistenceMapper<RefreshToken, RefreshTokenEntity> {

    @Mapping(source = "subject", target = "userId")
    @Mapping(source = "role", target = "userRole")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hashedToken", source = "token")
    RefreshTokenEntity toEntity(RefreshToken domain);

    @Override
    @Mapping(source = "userId", target = "subject")
    @Mapping(source = "userRole", target = "role")
    @Mapping(target = "token", ignore = true)
    RefreshToken toDomain(RefreshTokenEntity entity);
}