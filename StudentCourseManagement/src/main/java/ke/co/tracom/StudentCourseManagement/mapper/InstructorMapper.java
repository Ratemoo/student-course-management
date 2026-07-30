package ke.co.tracom.StudentCourseManagement.mapper;

import ke.co.tracom.StudentCourseManagement.dto.CourseRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.InstructorRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.InstructorResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Instructor;

public class InstructorMapper {
    public static Instructor toEntity(InstructorRequestDto dto){
        Instructor instructor= new Instructor();

        instructor.setFirstName(dto.getFirstName());
        instructor.setLastName(dto.getLastName());
        instructor.setEmail(dto.getEmail());

        return instructor;
    }

    public static InstructorResponseDto toResponseDto(Instructor instructor){

        InstructorResponseDto dto =
                new InstructorResponseDto();

        dto.setId(instructor.getId());
        dto.setFirstName(instructor.getFirstName());
        dto.setLastName(instructor.getLastName());
        dto.setEmail(instructor.getEmail());

        return dto;
    }
}
