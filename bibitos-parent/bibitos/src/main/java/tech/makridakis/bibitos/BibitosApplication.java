package tech.makridakis.bibitos;

import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tech.makridakis.bibitos.application.port.primary.StudentPort;
import tech.makridakis.bibitos.domain.model.StudentDomain;

import java.util.List;

@SpringBootApplication
public class BibitosApplication {

    static void main(String[] args) {
        SpringApplication.run(BibitosApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(StudentPort studentPort, Faker faker) {
        return runner -> {
            System.out.println("--- Anwendung gestartet ---");

            crudStudents(studentPort, faker);
        };
    }

    private void crudStudents(StudentPort studentPort, Faker faker) {
        
        createStudent("", studentPort, faker);

        getAllStudentsFromDb(studentPort);
        
        StudentDomain studentLauterbach = createStudent("Lauterbach",  studentPort, faker);

        StudentDomain updatedStudent = updateStudent(faker.name().firstName(), studentLauterbach, studentPort);

        deleteStudent(studentPort, updatedStudent);

        getAllStudentsFromDb(studentPort);
    }

    private static void deleteStudent(StudentPort studentPort, StudentDomain updatedStudent) {
        System.out.println("\nLösche Student mit der Id " + updatedStudent.getId() + " aus der Datenbank ...");
        studentPort.deleteStudentById(updatedStudent.getId());
        System.out.println("Student aus der Datenbank entfernt.");
    }

    private static StudentDomain updateStudent(String firstName, StudentDomain student, StudentPort studentPort) {
        System.out.println("\nÄndere den Vornamen des Studenten ...");
        student.setFirstName(firstName);
        System.out.println("Neuer Vorname: "  + student.getFirstName());
        System.out.println("Führe Update aus ... ");
        studentPort.updateStudent(student);
        System.out.println("Student geupdated.");
        System.out.println("Hole Student aus der Datenbank ...");
        StudentDomain updatedStudent = studentPort.getStudentById(student.getId());
        System.out.println(updatedStudent);
        return updatedStudent;
    }

    private static StudentDomain createStudent(String lastName, StudentPort studentPort, Faker faker) {
        int studentId;
        
        System.out.println("\nErzeuge Student ...");
        StudentDomain studentDomain = StudentDomain.builder()
                .firstName(faker.name().firstName())
                .lastName(lastName.isEmpty() ? faker.name().lastName() : lastName)
                .email(faker.internet().emailAddress())
                .build();
        System.out.println(studentDomain);
        System.out.println("\nSpeichere Student in die Datenbank ...");
        studentId = studentPort.createStudent(studentDomain);
        System.out.println("Student erfolgreich in die Datenbank gespeichert. Id: " + studentId);
        System.out.println("\nHole Student aus der Datenbank ...");
        StudentDomain retrievedStudent = studentPort.getStudentById(studentId);
        System.out.println("Student erfolgreich aus der Datenbank geholt.");
        System.out.println(retrievedStudent);
        return retrievedStudent;
    }

    private static void getAllStudentsFromDb(StudentPort studentPort) {
        System.out.println("\nHole alle Studenten aus der Datenbank ...");
        List<StudentDomain> students = studentPort.getAllStudents();
        students.forEach(System.out::println);
    }
}