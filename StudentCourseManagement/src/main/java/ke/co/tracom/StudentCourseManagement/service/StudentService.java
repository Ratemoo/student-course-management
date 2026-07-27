package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.entity.Student;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    public Student getStudent(@PathVariable Long id){
        return studentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student of id: " + id + "not found"));
    }

    public Student createStudent(@RequestBody Student student){
        return studentRepository.save(student);
    }

    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){

        student.setId(id);
        return studentRepository.save(student);
    }

    public String deleteStudent(@PathVariable Long id){

        studentRepository.deleteById(id);
        return "Student with id: " + id + " is deleted";
    }
}
