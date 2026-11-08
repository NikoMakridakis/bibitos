package tech.makridakis.bibitos.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.makridakis.bibitos.application.port.primary.EmployeePort;
import tech.makridakis.bibitos.application.port.secondary.EmployeeRepositoryPort;
import tech.makridakis.bibitos.domain.model.EmployeeDomain;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService implements EmployeePort {

    private final EmployeeRepositoryPort employeeRepositoryPort;

    @Override
    public List<EmployeeDomain> getAllEmployees() {
        return employeeRepositoryPort.findAll();
    }

    @Override
    public EmployeeDomain getEmployeeById(Long id) {
        return employeeRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee with id " + id + " not found"));
    }

    @Override
    public EmployeeDomain createEmployee(EmployeeDomain employee) {
        return employeeRepositoryPort.save(employee);
    }

    @Override
    public void deleteEmployeeById(Long id) {
        employeeRepositoryPort.deleteById(id);
    }

    @Override
    public EmployeeDomain updateEmployeeById(EmployeeDomain employee, Long id) {
        EmployeeDomain existingEmployee = getEmployeeById(id);
        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setEmail(employee.getEmail());
        return employeeRepositoryPort.save(existingEmployee);
    }
}