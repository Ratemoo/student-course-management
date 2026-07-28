package ke.co.tracom.StudentCourseManagement.dto;

import jakarta.validation.constraints.NotBlank;

public class StudentRequestDto {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is requires")
    private String lastName;

    @NotBlank(message = "Registration number is required")
    private String regNo;

//    Getters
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
    public void setFirstName( String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public void setRegNo(String regNo){
        this.regNo=regNo;
    }
}
