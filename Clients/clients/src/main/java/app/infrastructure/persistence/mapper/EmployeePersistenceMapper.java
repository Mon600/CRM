package app.infrastructure.persistence.mapper;

import app.infrastructure.persistence.entity.EmployeeEntity;
import app.domain.model.Employee;
import app.infrastructure.persistence.mapper.config.PersistenceMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = PersistenceMapperConfig.class)
public interface EmployeePersistenceMapper extends BaseUserPersistenceMapper<Employee, EmployeeEntity> {
}