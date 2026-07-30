package ke.co.tracom.StudentCourseManagement.dto;

public class CourseResponseDto {
    private Long id;
    private String courseCode;
    private String courseName;
    private Integer creditHours;
    private String instructorName;

//    Getters
    public Long getId(){
        return id;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public String getCourseName(){
        return courseName;
    }
    public Integer getCreditHours(){
        return creditHours;
    }
    public String getInstructorName(){
        return instructorName;
    }

//    Setters
    public void setId(Long id){
        this.id=id;
    }
    public void setCourseCode(String courseCode){
        this.courseCode=courseCode;
    }
    public void setCourseName(String courseName){
        this.courseName=courseName;
    }
    public void setCreditHours(Integer creditHours){
        this.creditHours=creditHours;
    }
    public void setInstructorName(String instructorName){
        this.instructorName=instructorName;
    }
}
