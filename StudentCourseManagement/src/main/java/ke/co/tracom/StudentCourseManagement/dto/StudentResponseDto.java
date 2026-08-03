package ke.co.tracom.StudentCourseManagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Student Response")
public class StudentResponseDto {

    @Schema(description = "Student id", example = "1")
    private Long id;
    @Schema(description = "Student's first name", example = "Susan")
    private String firstName;
    @Schema(description = "Student's last name", example = "Adhiambo")
    private String lastName;
    @Schema(description = "Student's Registration Number", example = "CIT-221-112")
    private String regNo;

//    Getters
    public Long getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getRegNo(){
        return regNo;
    }

//    Setters
    public void setId(Long id){
        this.id=id;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public void setRegNo(String regNo){
        this.regNo=regNo;
    }
}
