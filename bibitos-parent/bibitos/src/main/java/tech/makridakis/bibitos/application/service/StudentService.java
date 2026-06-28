package tech.makridakis.bibitos.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.makridakis.bibitos.application.port.primary.StudentPort;
import tech.makridakis.bibitos.application.port.secondary.StudentRepositoryPort;
import tech.makridakis.bibitos.domain.model.StudentDomain;

import java.util.List;

@RequiredArgsConstructor
@Service
public class StudentService implements StudentPort {

    private final StudentRepositoryPort studentRepositoryPort;

    @Override
    public void updateStudent(StudentDomain studentDomain) {
        studentRepositoryPort.updateByDomain(studentDomain);
    }

    @Override
    public void deleteStudentById(Integer id) {
        studentRepositoryPort.deleteById(id);
    }

    @Override
    public Integer createStudent(StudentDomain studentDomain) {
        return studentRepositoryPort.saveByDomain(studentDomain);
    }

    @Override
    public StudentDomain getStudentById(Integer id) {
        return studentRepositoryPort.findById(id);
    }

    @Override
    public List<StudentDomain> getAllStudents() {
        return studentRepositoryPort.findAll();
    }

    @Override
    public StudentDomain getStudentByLastName(String lastName) {
        return studentRepositoryPort.findStudentByLastName(lastName);
    }
}
