package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.StudentRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.StudentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Student;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.mapper.StudentMapper;
import ke.co.tracom.StudentCourseManagement.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public Page<StudentResponseDto> getStudents(Pageable pageable){
        return studentRepository.findAll(pageable)
                .map(StudentMapper:: toResponseDto);
    }

    public StudentResponseDto getStudent(Long id){
        Student student= studentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student of id: " + id + "not found"));

        return StudentMapper.toResponseDto(student);
    }

    public StudentResponseDto createStudent(StudentRequestDto dto) {

        Student student = StudentMapper.toEntity(dto);

        Student savedStudent = studentRepository.save(student);

        return StudentMapper.toResponseDto(savedStudent);
    }

    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto){
        Student student1= studentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student with id " + " not found"));

        student1.setFirstName(dto.getFirstName());
        student1.setLastName(dto.getLastName());
        student1.setRegNo(dto.getRegNo());

        Student updatedStudent= studentRepository.save(student1);

        return StudentMapper.toResponseDto(updatedStudent);
    }

    public String deleteStudent(Long id){

        studentRepository.deleteById(id);
        return "Student with id: " + id + " is deleted";
    }

    public List<StudentResponseDto> searchstudents(String name, Pageable pageable){
        return studentRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name,name, pageable)
                .stream()
                .map(StudentMapper::toResponseDto)
                .toList();
    }
}
