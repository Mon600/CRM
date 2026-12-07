package app.infrastructure.mapper.data;

import app.datalayer.entity.ClientEntity;
import app.domain.model.Client;
import app.infrastructure.mapper.config.PersistenceMapperConfig;
import org.mapstruct.Mapper;

import java.util.UUID;

@Mapper(config = PersistenceMapperConfig.class)
public interface ClientPersistenceMapper extends BaseUserPersistenceMapper<Client, ClientEntity> {

}
