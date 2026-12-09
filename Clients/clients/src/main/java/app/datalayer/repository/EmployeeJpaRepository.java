package app.datalayer.repository;

import app.datalayer.entity.EmployeeEntity;

import java.util.UUID;

public interface EmployeeJpaRepository extends EmailSearchableRepository<EmployeeEntity, UUID> {
}
