package ke.co.tracom.StudentCourseManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentRequestDto {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Registration number is required")
    private String regNo;

    // Getters

    public Long getUserId() {
        return userId;
    }

    public String getRegNo() {
        return regNo;
    }

    // Setters

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }
}