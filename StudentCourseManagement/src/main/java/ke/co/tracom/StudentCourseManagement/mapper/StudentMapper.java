package ke.co.tracom.StudentCourseManagement.mapper;

import ke.co.tracom.StudentCourseManagement.dto.StudentRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.StudentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Student;

public class StudentMapper {

    public static Student toEntity(StudentRequestDto dto) {

        Student student = new Student();

        student.setRegNo(dto.getRegNo());

        return student;
    }

    public static StudentResponseDto toResponseDto(Student student) {

        StudentResponseDto dto = new StudentResponseDto();

        dto.setId(student.getId());

        if (student.getUser() != null) {
            dto.setFirstName(student.getUser().getFirstName());
            dto.setLastName(student.getUser().getLastName());
        }

        dto.setRegNo(student.getRegNo());

        return dto;
    }
}