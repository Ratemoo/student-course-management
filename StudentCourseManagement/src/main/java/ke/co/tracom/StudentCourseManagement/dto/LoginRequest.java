package ke.co.tracom.StudentCourseManagement.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank(message = "Registration number is required")
    private String regNo;

    @NotBlank(message = "Password is required")
    private String password;


    // Getters

    public String getRegNo() {
        return regNo;
    }

    public String getPassword() {
        return password;
    }


    // Setters

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}