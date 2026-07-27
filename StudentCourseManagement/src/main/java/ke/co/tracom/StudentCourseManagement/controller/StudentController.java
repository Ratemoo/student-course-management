package ke.co.tracom.StudentCourseManagement.controller;

import jakarta.validation.Valid;
import ke.co.tracom.StudentCourseManagement.entity.Student;
import ke.co.tracom.StudentCourseManagement.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @GetMapping
    public ResponseEntity<List<Student>> getStudents(){
        List<Student> students= studentService.getStudents();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Student student=studentService.getStudent(id);
        return ResponseEntity.ok(student);
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student ){
        Student student1= studentService.createStudent(student);
        return ResponseEntity.ok(student1);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student){
        Student student1=studentService.updateStudent(id, student);
        return ResponseEntity.ok(student1);
    }

    @DeleteMapping("/{id")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        String student= studentService.deleteStudent(id);
        return ResponseEntity.ok(student);
    }
}
