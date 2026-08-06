package ke.co.tracom.StudentCourseManagement.dto;

import jakarta.validation.constraints.NotBlank;

public class RegisterRequest {
    @NotBlank
    private  String username;

    @NotBlank
    private String password;

    @NotBlank
    private String role;

//    Getters
    public String getUsername(){
        return username;
    }

    public String getPassword(){
        return password;
    }
    public String getRole(){
        return role;
    }

//    Setters
    public void setUsername(String username){
        this.username=username;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public void setRole(String role){
        this.role=role;
    }

}
