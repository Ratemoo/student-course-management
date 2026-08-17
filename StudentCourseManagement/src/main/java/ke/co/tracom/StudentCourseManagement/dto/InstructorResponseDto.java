package ke.co.tracom.StudentCourseManagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Instructor Response")
public class InstructorResponseDto {

    @Schema(example = "1")
    private Long id;

    @Schema(example = "STAFF-001")
    private String staffNo;

    @Schema(example = "John")
    private String firstName;

    @Schema(example = "Doe")
    private String lastName;

    @Schema(example = "john.doe")
    private String username;


    // Getters

    public Long getId() {
        return id;
    }

    public String getStaffNo() {
        return staffNo;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUsername() {
        return username;
    }


    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setStaffNo(String staffNo) {
        this.staffNo = staffNo;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}