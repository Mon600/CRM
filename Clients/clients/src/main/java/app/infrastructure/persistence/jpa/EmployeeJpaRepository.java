package app.infrastructure.persistence.jpa;

import app.infrastructure.persistence.entity.EmployeeEntity;
import app.infrastructure.persistence.jpa.base.EmailSearchableRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeJpaRepository extends EmailSearchableRepository<EmployeeEntity> {
}