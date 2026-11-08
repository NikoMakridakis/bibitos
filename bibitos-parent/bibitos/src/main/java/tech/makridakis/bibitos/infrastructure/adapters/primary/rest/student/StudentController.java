package tech.makridakis.bibitos.infrastructure.adapters.primary.rest.student;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.makridakis.bibitos.application.port.primary.StudentPort;
import tech.makridakis.bibitos.domain.model.StudentDomain;
import tech.makridakis.bibitos.infrastructure.adapters.primary.rest.student.mapper.StudentRequestMapper;
import tech.makridakis.bibitos.infrastructure.adapters.primary.rest.student.request.StudentRequest;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.StudentAdapter;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentPort studentAdapter;
    private final StudentRequestMapper studentRequestMapper;

    @PostMapping("/create")
    public ResponseEntity<StudentDomain> createStudent(@Valid @RequestBody StudentRequest studentRequest) {
        StudentDomain studentDomain = studentRequestMapper.toDomain(studentRequest);
        Integer id = studentAdapter.createStudent(studentDomain);
        studentDomain.setId(id);
        return ResponseEntity.ok(studentDomain);
    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentDomain>> getAllStudents() {
        return ResponseEntity.ok(studentAdapter.getAllStudents());
    }

    @GetMapping("{studentId}")
    public ResponseEntity<StudentDomain> getStudentById(@PathVariable("studentId") Integer studentId) {
        return ResponseEntity.ok(studentAdapter.getStudentById(studentId));
    }
}
