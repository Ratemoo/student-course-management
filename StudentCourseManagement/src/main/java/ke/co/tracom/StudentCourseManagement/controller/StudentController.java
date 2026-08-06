package ke.co.tracom.StudentCourseManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import ke.co.tracom.StudentCourseManagement.dto.StudentRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.StudentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Student;
import ke.co.tracom.StudentCourseManagement.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @Operation(summary = "Retrieve all students")
    @GetMapping
    public ResponseEntity<Page<StudentResponseDto>> getStudents(Pageable pageable){
        Page<StudentResponseDto> students= studentService.getStudents(pageable);
        return ResponseEntity.ok(students);
    }

    @Operation(summary = "Retrieve a student by their id")
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudent(@Parameter(description = "Student id")
                                                             @PathVariable Long id){
        StudentResponseDto student=studentService.getStudent(id);
        return ResponseEntity.ok(student);
    }

    @Operation(summary = "Create a new student")
    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@Valid @Parameter(description = "Student details")
                                                                @RequestBody StudentRequestDto dto ){
        StudentResponseDto response= studentService.createStudent(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(summary = "Update a student by their id")
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(@Parameter(description = "Student id and updated details")
                                                                @PathVariable Long id, @RequestBody StudentRequestDto dto){
        StudentResponseDto student1=studentService.updateStudent(id, dto);
        return ResponseEntity.ok(student1);
    }

    @Operation(summary = "Delete a student by their id")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@Parameter(description = "Student id")
                                                    @PathVariable Long id){
        return ResponseEntity.ok(studentService.deleteStudent(id));
    }

    @Operation(summary = "Search a student by their first or last name")
    @GetMapping("/search")
    public ResponseEntity<List<StudentResponseDto>> searchStudents(@Parameter(description = "Student's name")
                                                                       @RequestParam String name, Pageable pageable){
        return ResponseEntity.ok(studentService.searchstudents(name, pageable));
    }

    @Operation(summary = "Get individual details")
    @GetMapping("/me")
    public String me(Authentication authentication){

        return authentication.getName();
    }
}
