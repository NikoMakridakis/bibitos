package tech.makridakis.bibitos.application.port.secondary;

import tech.makridakis.bibitos.domain.model.EmployeeDomain;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepositoryPort {

    EmployeeDomain save(EmployeeDomain employee);

    void deleteById(Long id);

    Optional<EmployeeDomain> findById(Long id);

    List<EmployeeDomain> findAll();
}