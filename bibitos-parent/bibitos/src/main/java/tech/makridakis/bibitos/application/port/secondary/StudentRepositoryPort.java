package tech.makridakis.bibitos.application.port.secondary;

import tech.makridakis.bibitos.domain.model.StudentDomain;

import java.util.List;

public interface StudentRepositoryPort {

    Integer saveByDomain(StudentDomain student);

    void updateByDomain(StudentDomain studentDomain);

    void deleteById(Integer id);

    StudentDomain findById(Integer id);

    List<StudentDomain> findAll();

    StudentDomain findStudentByLastName(String lastName);
}
