package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.entity.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class StudentService {

    public List<Student> getStudents(){
        return List.of(
                new Student(1L, "Brian", "Ratemo", "CIT-227-117"),
                new Student(2L, "John", "Doe", "CIT-221-002")
        );
    }

    public Student getStudent(@PathVariable Long id){

        Student student= new Student(id,"Brian", "Ratemo","CIT-227-116");
        return student;
    }

    public Student createStudent(@RequestBody Student student){
        return student;
    }

    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){

        student.setId(id);
        return student;
    }

    public String deleteStudent(@PathVariable Long id){
        return "Student with id: " + id + " is deleted";
    }
}
