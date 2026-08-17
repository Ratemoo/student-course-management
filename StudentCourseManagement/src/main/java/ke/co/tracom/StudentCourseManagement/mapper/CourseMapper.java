package ke.co.tracom.StudentCourseManagement.mapper;

import ke.co.tracom.StudentCourseManagement.dto.CourseRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.CourseResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Course;

public class CourseMapper {

    public static Course toEntity(CourseRequestDto dto) {

        Course course = new Course();

        course.setCourseCode(dto.getCourseCode());
        course.setCourseName(dto.getCourseName());
        course.setCreditHours(dto.getCreditHours());

        return course;
    }


    public static CourseResponseDto toResponseDto(Course course) {

        CourseResponseDto dto = new CourseResponseDto();

        dto.setId(course.getId());
        dto.setCourseCode(course.getCourseCode());
        dto.setCourseName(course.getCourseName());
        dto.setCreditHours(course.getCreditHours());

        if (course.getInstructor() != null
                && course.getInstructor().getUser() != null) {

            dto.setInstructorName(
                    course.getInstructor().getUser().getFirstName()
                            + " "
                            + course.getInstructor().getUser().getLastName()
            );
        }

        return dto;
    }
}