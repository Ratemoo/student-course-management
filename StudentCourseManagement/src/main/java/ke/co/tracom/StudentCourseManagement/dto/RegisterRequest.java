package ke.co.tracom.StudentCourseManagement.dto;

import jakarta.validation.constraints.NotBlank;
import ke.co.tracom.StudentCourseManagement.entity.Role;

public class RegisterRequest {
    @NotBlank
    private  String username;

    @NotBlank
    private String password;

    @NotBlank
    private Role role;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

//    Getters
    public String getUsername(){
        return username;
    }

    public String getPassword(){
        return password;
    }
    public Role getRole(){
        return role;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

//    Setters
    public void setUsername(String username){
        this.username=username;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public void setRole(Role role){
        this.role=role;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }

}
