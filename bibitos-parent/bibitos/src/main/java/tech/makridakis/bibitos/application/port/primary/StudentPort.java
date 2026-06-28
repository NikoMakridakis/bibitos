package tech.makridakis.bibitos.application.port.primary;

import tech.makridakis.bibitos.domain.model.StudentDomain;

import java.util.List;

public interface StudentPort {

    Integer createStudent(StudentDomain studentDomain);

    StudentDomain getStudentById(Integer id);

    List<StudentDomain> getAllStudents();

    StudentDomain getStudentByLastName(String lastName);

    void updateStudent(StudentDomain studentDomain);

    void deleteStudentById(Integer id);

}
