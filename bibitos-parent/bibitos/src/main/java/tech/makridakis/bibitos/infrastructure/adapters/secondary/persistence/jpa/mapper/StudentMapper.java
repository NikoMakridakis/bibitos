package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.mapper;

import org.mapstruct.Mapper;
import tech.makridakis.bibitos.common.GenericMapper;
import tech.makridakis.bibitos.domain.model.StudentDomain;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.StudentEntity;

@Mapper(componentModel = "spring")
public interface StudentMapper extends GenericMapper<StudentDomain, StudentEntity> { }
