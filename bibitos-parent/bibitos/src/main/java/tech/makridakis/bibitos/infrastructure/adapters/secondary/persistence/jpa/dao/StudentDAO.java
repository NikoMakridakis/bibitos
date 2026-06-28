package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.dao;

import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.StudentEntity;

import java.util.List;

public interface StudentDAO {

    StudentEntity save(StudentEntity studentEntity);

    StudentEntity findById(Integer id);

    List<StudentEntity> findAll();

    StudentEntity findStudentByLastName(String lastName);

    void update(StudentEntity studentEntity);

    void delete(Integer id);
}
