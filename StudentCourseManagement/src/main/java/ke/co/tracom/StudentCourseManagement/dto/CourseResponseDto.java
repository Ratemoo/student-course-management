package ke.co.tracom.StudentCourseManagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Course response")
public class CourseResponseDto {

    @Schema(description = "Course id", example = "1")
    private Long id;

    @Schema(description = "Course code", example = "CCE-123")
    private String courseCode;

    @Schema(description = "Course Name", example = "Database Systems")
    private String courseName;

    @Schema(description = "Credit hours", example = "2")
    private Integer creditHours;

    @Schema(description = "Instructor's name", example = "John Doe")
    private String instructorName;


    // =========================
    // Getters
    // =========================

    public Long getId() {
        return id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public Integer getCreditHours() {
        return creditHours;
    }

    public String getInstructorName() {
        return instructorName;
    }


    // =========================
    // Setters
    // =========================

    public void setId(Long id) {
        this.id = id;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCreditHours(Integer creditHours) {
        this.creditHours = creditHours;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }
}