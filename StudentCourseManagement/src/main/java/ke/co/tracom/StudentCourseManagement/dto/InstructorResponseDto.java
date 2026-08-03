package ke.co.tracom.StudentCourseManagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Instructor Response")
public class InstructorResponseDto {

    @Schema(description = "Instructor id", example = "1")
    private Long id;
    @Schema(description = "Instructor's first name", example="Moses")
    private String firstName;
    @Schema(description = "Instructor's last name", example = "Omondi")
    private String lastName;
    @Schema(description = "Instructor's email", example = "mosesomondi@gmail.com")
    private String email;

//  Getters
    public Long getId(){
        return id;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getEmail(){
        return email;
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

    public void setEmail(String email){
        this.email=email;
    }
}
