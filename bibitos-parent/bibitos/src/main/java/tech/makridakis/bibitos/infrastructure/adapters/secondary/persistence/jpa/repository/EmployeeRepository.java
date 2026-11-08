package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
