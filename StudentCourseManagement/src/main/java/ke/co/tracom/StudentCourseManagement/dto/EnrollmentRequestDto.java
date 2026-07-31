package ke.co.tracom.StudentCourseManagement.dto;

import jakarta.validation.constraints.NotNull;

public class EnrollmentRequestDto {

    @NotNull
    private Long studentId;

    @NotNull
    private Long courseId;

    @NotNull
    private String semester;

    @NotNull
    private String academicYear;

    private String grade;

    //Getter
    public Long getStudentId(){
        return studentId;
    }
    public Long getCourseId(){
        return courseId;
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
    public void setStudentId(Long studentId){
        this.studentId=studentId;
    }
    public void setCourseId(Long courseId){
        this.courseId=courseId;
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
