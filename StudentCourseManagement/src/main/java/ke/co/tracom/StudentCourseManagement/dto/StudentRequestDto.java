package ke.co.tracom.StudentCourseManagement.dto;

import jakarta.validation.constraints.NotBlank;

public class StudentRequestDto {

    @NotBlank(message = "Registration number is required")
    private String regNo;

    private Long userId;

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}