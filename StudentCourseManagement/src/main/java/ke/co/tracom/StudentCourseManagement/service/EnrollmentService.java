package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.EnrollmentRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.EnrollmentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Course;
import ke.co.tracom.StudentCourseManagement.entity.Enrollment;
import ke.co.tracom.StudentCourseManagement.entity.Student;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.mapper.EnrollmentMapper;
import ke.co.tracom.StudentCourseManagement.repository.CourseRepository;
import ke.co.tracom.StudentCourseManagement.repository.EnrollmentRepository;
import ke.co.tracom.StudentCourseManagement.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             CourseRepository courseRepository,
                             StudentRepository studentRepository){
        this.enrollmentRepository=enrollmentRepository;
        this.courseRepository=courseRepository;
        this.studentRepository=studentRepository;
    }

    public EnrollmentResponseDto createEnrollment(EnrollmentRequestDto dto){
        Student student= studentRepository.findById(dto.getStudentId())
                .orElseThrow(()-> new ResourceNotFoundException("Student not found"));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(()-> new ResourceNotFoundException("Course not found"));

        if(enrollmentRepository.existsByStudentIdAndCourseIdAndSemesterAndAcademicYear(
                dto.getStudentId(),
                dto.getCourseId(),
                dto.getSemester(),
                dto.getAcademicYear()
        )){
            throw new IllegalArgumentException("Student already exists");
        }

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester(dto.getSemester());
        enrollment.setAcademicYear(dto.getAcademicYear());
        enrollment.setGrade(dto.getGrade());

        Enrollment savedEnrollment= enrollmentRepository.save(enrollment);
        return EnrollmentMapper.toResponseDto(savedEnrollment);
    }

    public Page<EnrollmentResponseDto> getEnrollments(Pageable pageable){
        return enrollmentRepository.findAll(pageable)
                .map(EnrollmentMapper::toResponseDto);

    }

    public EnrollmentResponseDto getEnrollmentById(Long id){
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Enrollment not found"));

        return EnrollmentMapper.toResponseDto(enrollment);
    }

    public EnrollmentResponseDto updateEnrollment(Long id, EnrollmentRequestDto dto){
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Enrollment not found"));

        Student student = studentRepository.findById(dto.getStudentId())
                        .orElseThrow(()->new ResourceNotFoundException("Student not found"));

        Course course = courseRepository.findById(dto.getCourseId())
                        .orElseThrow(()->new ResourceNotFoundException("Course not found"));

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester(dto.getSemester());
        enrollment.setAcademicYear(dto.getAcademicYear());
        enrollment.setGrade(dto.getGrade());

        Enrollment updatedEnrollment= enrollmentRepository.save(enrollment);

        return EnrollmentMapper.toResponseDto(updatedEnrollment);
    }

    public String deleteEnrollment(Long id){
        Enrollment enrollment= enrollmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Enrollment not found"));

        enrollmentRepository.delete(enrollment);

        return "Enrollment deleted successfully";
    }

    public List<EnrollmentResponseDto> searchBySemester(String semester, Pageable pageable){
        return enrollmentRepository.findBySemester(semester, pageable)
                .stream()
                .map(EnrollmentMapper::toResponseDto)
                .toList();
    }

}
