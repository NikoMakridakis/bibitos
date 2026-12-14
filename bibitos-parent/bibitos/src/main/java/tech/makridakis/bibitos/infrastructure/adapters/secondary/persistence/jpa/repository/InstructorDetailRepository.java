package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.InstructorDetailEntity;

@RepositoryRestResource(path = "instructor_details")
public interface InstructorDetailRepository extends JpaRepository<InstructorDetailEntity, Long> {
}
