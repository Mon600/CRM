package app.infrastructure.persistence.jpa;

import app.infrastructure.persistence.entity.EmployeeEntity;
import app.infrastructure.persistence.jpa.base.EmailSearchableRepository;


public interface EmployeeJpaRepository extends EmailSearchableRepository<EmployeeEntity> {
}