package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import tech.makridakis.bibitos.common.GenericEntityMapper;
import tech.makridakis.bibitos.domain.model.EmployeeDomain;
import tech.makridakis.bibitos.domain.model.StudentDomain;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.EmployeeEntity;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.StudentEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EmployeeEntityMapper extends GenericEntityMapper<EmployeeDomain, EmployeeEntity> { }
