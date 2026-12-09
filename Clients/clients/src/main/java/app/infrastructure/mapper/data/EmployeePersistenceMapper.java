package app.infrastructure.mapper.data;

import app.datalayer.entity.EmployeeEntity;
import app.domain.model.Employee;
import app.infrastructure.mapper.config.PersistenceMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = PersistenceMapperConfig.class)
public interface EmployeePersistenceMapper extends BaseUserPersistenceMapper<Employee, EmployeeEntity> {
}
