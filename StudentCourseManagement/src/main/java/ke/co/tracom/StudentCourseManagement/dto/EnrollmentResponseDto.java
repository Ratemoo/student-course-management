package ke.co.tracom.StudentCourseManagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Enrollment Response")
public class EnrollmentResponseDto {
    @Schema(description = "Enrollment id", example = "1")
    private Long id;
    @Schema(description = "Student Name", example = "Brian Ratemo")
    private String studentName;
    @Schema(description = "Course Code", example = "CCE-123")
    private String courseCode;
    @Schema(description = "Course name", example = "Database System")
    private String courseName;
    @Schema(description = "Semester", example = "2")
    private String semester;
    @Schema(description = "Academic Year", example = "2025/2026")
    private String academicYear;
    @Schema(description = "Grade", example = "A")
    private String grade;

//    Getters
    public Long getId(){
        return id;
    }

    public String getStudentName(){
        return studentName;
    }
    public String getCourseName(){
        return courseName;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public String getSemester(){
        return semester;
    }
    public String getAcademicYear(){
        return academicYear;
    }
    public String getGrade(){
        return grade;
    }

//    Setters
    public void setId(Long id){
        this.id = id;
    }
    public void setStudentName(String studentName){
        this.studentName= studentName;
    }
    public void setCourseCode(String courseCode){
        this.courseCode=courseCode;
    }
    public void setCourseName(String courseName){
        this.courseName=courseName;
    }
    public void setSemester(String semester){
        this.semester=semester;
    }
    public void setAcademicYear(String academicYear){
        this.academicYear=academicYear;
    }
    public void setGrade(String grade){
        this.grade=grade;
    }
}
