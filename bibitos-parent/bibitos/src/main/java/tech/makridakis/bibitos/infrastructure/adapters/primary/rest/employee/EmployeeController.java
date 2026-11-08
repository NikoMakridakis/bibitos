package tech.makridakis.bibitos.infrastructure.adapters.primary.rest.employee;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.makridakis.bibitos.application.port.primary.EmployeePort;
import tech.makridakis.bibitos.domain.model.EmployeeDomain;
import tech.makridakis.bibitos.infrastructure.adapters.primary.rest.employee.mapper.EmployeeRequestMapper;
import tech.makridakis.bibitos.infrastructure.adapters.primary.rest.employee.request.EmployeeRequest;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeePort employeePort;
    private final EmployeeRequestMapper employeeRequestMapper;

    @PostMapping("/create")
    public ResponseEntity<EmployeeDomain> createEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
        EmployeeDomain domainToCreate = employeeRequestMapper.toDomain(employeeRequest);
        EmployeeDomain createdDomain = employeePort.createEmployee(domainToCreate);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdDomain);
    }

    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeDomain>> getAllEmployees() {
        List<EmployeeDomain> employees = employeePort.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDomain> getEmployeeById(@PathVariable("employeeId") Long employeeId) {
        EmployeeDomain employee = employeePort.getEmployeeById(employeeId);
        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable("employeeId") Long employeeId) {
        employeePort.deleteEmployeeById(employeeId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<EmployeeDomain> updateEmployeeById(
            @PathVariable("employeeId") Long employeeId,
            @Valid @RequestBody EmployeeRequest employeeRequest) {

        EmployeeDomain domainUpdates = employeeRequestMapper.toDomain(employeeRequest);
        EmployeeDomain updatedDomain = employeePort.updateEmployeeById(domainUpdates, employeeId);

        return ResponseEntity.ok(updatedDomain);
    }
}