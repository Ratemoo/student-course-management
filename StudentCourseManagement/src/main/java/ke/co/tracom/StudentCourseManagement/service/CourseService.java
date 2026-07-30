package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.CourseRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.CourseResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Course;
import ke.co.tracom.StudentCourseManagement.entity.Instructor;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.mapper.CourseMapper;
import ke.co.tracom.StudentCourseManagement.repository.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private  final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseRepository(CourseRepository courseRepository, InstructorRepository instructorRepository){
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
}
