package tech.makridakis.bibitos.infrastructure.adapters.primary.rest.student.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import tech.makridakis.bibitos.common.GenericRequestMapper;
import tech.makridakis.bibitos.domain.model.StudentDomain;
import tech.makridakis.bibitos.infrastructure.adapters.primary.rest.student.request.StudentRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentRequestMapper extends GenericRequestMapper<StudentDomain, StudentRequest> {
}
