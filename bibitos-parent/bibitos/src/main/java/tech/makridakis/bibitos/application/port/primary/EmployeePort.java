package tech.makridakis.bibitos.application.port.primary;

import tech.makridakis.bibitos.domain.model.EmployeeDomain;
import java.util.List;

public interface EmployeePort {

    List<EmployeeDomain> getAllEmployees();

    EmployeeDomain getEmployeeById(Long id);

    EmployeeDomain createEmployee(EmployeeDomain employee);

    void deleteEmployeeById(Long id);

    EmployeeDomain updateEmployeeById(EmployeeDomain employee, Long id);
}