package ke.co.tracom.StudentCourseManagement.mapper;

import ke.co.tracom.StudentCourseManagement.dto.InstructorRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.InstructorResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Instructor;

public class InstructorMapper {

    public static Instructor toEntity(InstructorRequestDto dto) {

        Instructor instructor = new Instructor();

        instructor.setStaffNo(dto.getStaffNo());

        return instructor;
    }


    public static InstructorResponseDto toResponseDto(Instructor instructor) {

        InstructorResponseDto dto = new InstructorResponseDto();

        dto.setId(instructor.getId());
        dto.setStaffNo(instructor.getStaffNo());

        if (instructor.getUser() != null) {

            dto.setFirstName(instructor.getUser().getFirstName());
            dto.setLastName(instructor.getUser().getLastName());
            dto.setUsername(instructor.getUser().getUsername());
        }

        return dto;
    }
}