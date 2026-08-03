package ke.co.tracom.StudentCourseManagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class CourseRequestDto {
    @NotBlank(message = "Course code is required")
    private String courseCode;

    @NotBlank(message = "Course name is required")
    private String courseName;

    @NotNull
    @Min(1)
    private Integer creditHours;

    @Id
    private Long instructorId;

//    Getters
    public String getCourseCode(){
        return courseCode;
    }
    public String getCourseName(){
        return courseName;
    }
    public Integer getCreditHours(){
        return creditHours;
    }
    public Long getInstructorId(){
        return instructorId;
    }

//    Setters
    public void setCourseCode(String courseCode){
        this.courseCode=courseCode;
    }
    public void setCourseName(String courseName){
        this.courseName=courseName;
    }
    public void setCreditHours(Integer creditHours){
        this.creditHours=creditHours;
    }
    public void setInstructorId(Long instructorId){
        this.instructorId=instructorId;
    }
}
