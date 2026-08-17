package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.StudentRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.StudentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.AppUser;
import ke.co.tracom.StudentCourseManagement.entity.Student;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.mapper.StudentMapper;
import ke.co.tracom.StudentCourseManagement.repository.AppUserRepository;
import ke.co.tracom.StudentCourseManagement.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final AppUserRepository appUserRepository;

    public StudentService(StudentRepository studentRepository,
                          AppUserRepository appUserRepository) {
        this.studentRepository = studentRepository;
        this.appUserRepository = appUserRepository;
    }

    public StudentResponseDto createStudent(StudentRequestDto dto) {

        AppUser user = appUserRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Student student = new Student();

        student.setRegNo(dto.getRegNo());
        student.setUser(user);

        Student savedStudent = studentRepository.save(student);

        return StudentMapper.toResponseDto(savedStudent);
    }

    public Page<StudentResponseDto> getStudents(Pageable pageable) {

        return studentRepository.findAll(pageable)
                .map(StudentMapper::toResponseDto);
    }

    public StudentResponseDto getStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        return StudentMapper.toResponseDto(student);
    }

    public StudentResponseDto updateStudent(Long id,
                                            StudentRequestDto dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        AppUser user = appUserRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        student.setRegNo(dto.getRegNo());
        student.setUser(user);

        Student updatedStudent = studentRepository.save(student);

        return StudentMapper.toResponseDto(updatedStudent);
    }

    public String deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        studentRepository.delete(student);

        return "Student deleted successfully.";
    }

    public List<StudentResponseDto> searchStudents(String name,
                                                   Pageable pageable) {

        return studentRepository
                .findByUserFirstNameContainingIgnoreCaseOrUserLastNameContainingIgnoreCase(
                        name,
                        name,
                        pageable
                )
                .stream()
                .map(StudentMapper::toResponseDto)
                .toList();
    }
}