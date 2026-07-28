package ke.co.tracom.StudentCourseManagement.mapper;

import ke.co.tracom.StudentCourseManagement.dto.StudentRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.StudentResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.Student;

public class StudentMapper {

    public static Student toEntity(StudentRequestDto dto){
        Student student = new Student();

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setRegNo(dto.getRegNo());

        return student;
    }

    public static StudentResponseDto toResponseDto(Student student){
        StudentResponseDto dto = new StudentResponseDto();

        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setRegNo(student.getRegNo());

        return dto;
    }


}
