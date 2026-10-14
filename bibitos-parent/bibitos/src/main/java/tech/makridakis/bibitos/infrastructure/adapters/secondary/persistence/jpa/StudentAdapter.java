package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tech.makridakis.bibitos.application.port.secondary.StudentRepositoryPort;
import tech.makridakis.bibitos.domain.model.StudentDomain;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.dao.StudentDAO;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.StudentEntity;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.mapper.StudentEntityMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class StudentAdapter implements StudentRepositoryPort {

    private final StudentDAO studentRepository;
    private final StudentEntityMapper studentMapper;

    @Override
    public Integer saveByDomain(StudentDomain student) {
        StudentEntity studentEntity = studentMapper.toEntity(student);

        StudentEntity savedEntity = studentRepository.save(studentEntity);

        return savedEntity.getId();
    }

    @Override
    public void updateByDomain(StudentDomain studentDomain) {
        StudentEntity studentEntity = studentMapper.toEntity(studentDomain);

        studentRepository.update(studentEntity);
    }

    @Override
    public void deleteById(Integer id) {
        studentRepository.delete(id);
    }

    @Override
    public StudentDomain findById(Integer id) {
        StudentEntity studentEntity = studentRepository.findById(id);

        return studentMapper.toDomain(studentEntity);
    }

    @Override
    public List<StudentDomain> findAll() {
        List<StudentEntity> studentEntities = studentRepository.findAll();

        return studentMapper.toDomains(studentEntities);
    }

    @Override
    public StudentDomain findStudentByLastName(String lastName) {
        StudentEntity studentEntity = studentRepository.findStudentByLastName(lastName);

        return studentMapper.toDomain(studentEntity);
    }
}
