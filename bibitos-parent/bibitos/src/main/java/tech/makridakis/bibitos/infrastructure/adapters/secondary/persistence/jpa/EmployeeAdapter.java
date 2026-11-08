package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tech.makridakis.bibitos.application.port.secondary.EmployeeRepositoryPort;
import tech.makridakis.bibitos.domain.model.EmployeeDomain;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.EmployeeEntity;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.mapper.EmployeeEntityMapper;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class EmployeeAdapter implements EmployeeRepositoryPort {

    private final EmployeeRepository repository;
    private final EmployeeEntityMapper mapper;

    @Override
    public EmployeeDomain save(EmployeeDomain employee) {
        EmployeeEntity entity = mapper.toEntity(employee);
        EmployeeEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<EmployeeDomain> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<EmployeeDomain> findAll() {
        return mapper.toDomains(repository.findAll());
    }
}