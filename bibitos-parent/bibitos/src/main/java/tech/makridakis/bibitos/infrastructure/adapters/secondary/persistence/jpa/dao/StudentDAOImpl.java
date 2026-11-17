package tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.dao;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.entity.StudentEntity;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class StudentDAOImpl implements StudentDAO {

    private final EntityManager entityManager;

    @Override
    @Transactional
    public StudentEntity save(StudentEntity studentEntity) {
        entityManager.persist(studentEntity);
        return studentEntity;
    }

    @Override
    public StudentEntity findById(Integer id) {
        return entityManager.find(StudentEntity.class, id);
    }

    @Override
    public List<StudentEntity> findAll() {
        return entityManager.createQuery("FROM StudentEntity ORDER BY lastName", StudentEntity.class).getResultList();
    }

    @Override
    public StudentEntity findStudentByLastName(String lastName) {
        return entityManager.createQuery("FROM StudentEntity WHERE lastName = :lastName", StudentEntity.class)
                .setParameter("lastName", lastName)
                .getSingleResult();
    }

    @Override
    @Transactional
    public void update(StudentEntity studentEntity) {
        entityManager.merge(studentEntity);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        StudentEntity studentEntity = entityManager.find(StudentEntity.class, id);
        entityManager.remove(studentEntity);
    }
}
