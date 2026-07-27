package ke.co.tracom.StudentCourseManagement.controller;

import ke.co.tracom.StudentCourseManagement.entity.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/students")
public class StudentController {

    @GetMapping
    public List<Student> getStudents(){
        return List.of(
                new Student(1L, "Brian", "Ratemo", "CIT-227-117"),
                new Student(2L, "John", "Doe", "CIT-221-002")
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){

        Student student= new Student(id,"Brian", "Ratemo","CIT-227-116");
        return ResponseEntity.ok(student);
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return student;
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){

        student.setId(id);
        return student;
    }

    @DeleteMapping("/{id")
    public String deleteStudent(@PathVariable Long id){
        return "Student with id: " + id + " is deleted";
    }
}
