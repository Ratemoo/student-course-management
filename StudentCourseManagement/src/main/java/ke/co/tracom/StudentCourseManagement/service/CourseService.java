package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.CourseRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.CourseResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Course;
import ke.co.tracom.StudentCourseManagement.entity.Instructor;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.mapper.CourseMapper;
import ke.co.tracom.StudentCourseManagement.mapper.StudentMapper;
import ke.co.tracom.StudentCourseManagement.repository.CourseRepository;
import ke.co.tracom.StudentCourseManagement.repository.InstructorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private  final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository){
        this.courseRepository=courseRepository;
        this.instructorRepository=instructorRepository;
    }

    public CourseResponseDto createCourse(CourseRequestDto dto){
        Instructor instructor= instructorRepository.findById(dto.getInstructorId())
                .orElseThrow(()-> new ResourceNotFoundException("Instructor not found"));

        Course course = new Course();

        course.setCourseCode(dto.getCourseCode());
        course.setCourseName(dto.getCourseName());
        course.setCreditHrs(dto.getCreditHours());
        course.setInstructor(instructor);

        Course savedCourse = courseRepository.save(course);

        return CourseMapper.toResponseDto(savedCourse);
    }

    public Page<CourseResponseDto> getAllCourses(Pageable pageable){
        return courseRepository.findAll(pageable)
                .map(CourseMapper::toResponseDto);
    }

    public CourseResponseDto getCourseById(Long id){
        Course course= courseRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Course not found"));

        return CourseMapper.toResponseDto(course);
    }

    public CourseResponseDto updateCourse(Long id, CourseRequestDto dto){
        Course course = courseRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Course not found"));

        course.setCourseCode(dto.getCourseCode());
        course.setCourseName(dto.getCourseName());
        course.setCreditHrs(dto.getCreditHours());

        Course updatedCourse= courseRepository.save(course);

        return CourseMapper.toResponseDto(updatedCourse);
    }

    public String deleteCourse(Long id){
        Course course = courseRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Course not found"));

        courseRepository.deleteById(id);
        return "Course deleted successfully";
    }

    public List<CourseResponseDto> searchCourses(String name, Pageable pageable){
        return courseRepository.findByCourseCodeContainingIgnoreCaseOrCourseNameContainingIgnoreCase(name, name, pageable)
                .stream()
                .map(CourseMapper::toResponseDto)
                .toList();
    }
}
