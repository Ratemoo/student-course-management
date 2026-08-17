package ke.co.tracom.StudentCourseManagement.mapper;

import ke.co.tracom.StudentCourseManagement.dto.EnrollmentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Enrollment;

public class EnrollmentMapper {

    public static EnrollmentResponseDto toResponseDto(Enrollment enrollment) {

        EnrollmentResponseDto dto = new EnrollmentResponseDto();

        dto.setId(enrollment.getId());

        dto.setStudentName(
                enrollment.getStudent().getUser().getFirstName()
                        + " "
                        + enrollment.getStudent().getUser().getLastName()
        );

        dto.setCourseCode(
                enrollment.getCourse().getCourseCode()
        );

        dto.setCourseName(
                enrollment.getCourse().getCourseName()
        );

        dto.setSemester(
                enrollment.getSemester()
        );

        dto.setAcademicYear(
                enrollment.getAcademicYear()
        );

        dto.setGrade(
                enrollment.getGrade()
        );

        return dto;
    }
}