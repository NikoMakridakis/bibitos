package tech.makridakis.bibitos.infrastructure.adapters.primary.rest.employee.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import tech.makridakis.bibitos.common.GenericRequestMapper;
import tech.makridakis.bibitos.domain.model.EmployeeDomain;
import tech.makridakis.bibitos.infrastructure.adapters.primary.rest.employee.request.EmployeeRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EmployeeRequestMapper extends GenericRequestMapper<EmployeeDomain, EmployeeRequest> {
}
