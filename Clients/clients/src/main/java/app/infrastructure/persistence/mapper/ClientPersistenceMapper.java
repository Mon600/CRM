package app.infrastructure.persistence.mapper;

import app.infrastructure.persistence.entity.ClientEntity;
import app.domain.model.Client;
import app.infrastructure.persistence.mapper.config.PersistenceMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = PersistenceMapperConfig.class)
public interface ClientPersistenceMapper extends BaseUserPersistenceMapper<Client, ClientEntity> {

}