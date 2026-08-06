package ke.co.tracom.StudentCourseManagement.mapper;

import ke.co.tracom.StudentCourseManagement.dto.StudentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public StudentResponseDto toResponseDto(Student student) {

        StudentResponseDto dto = new StudentResponseDto();

        dto.setId(student.getId());
        dto.setRegNo(student.getRegNo());

        dto.setFirstName(student.getUser().getFirstName());
        dto.setLastName(student.getUser().getLastName());

        return dto;
    }
}