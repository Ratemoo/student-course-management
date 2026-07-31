package ke.co.tracom.StudentCourseManagement.dto;

public class EnrollmentResponseDto {
    private Long id;

    private String studentName;
    private String courseCode;
    private String courseName;
    private String semester;
    private String academicYear;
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
