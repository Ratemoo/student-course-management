package ke.co.tracom.StudentCourseManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Course code is required")
    private String courseCode;

    @NotBlank(message = "Course name is required")
    private String courseName;

    @NotBlank(message = "Credit hours is required")
    private int creditHrs;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments = new ArrayList<>();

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

    public int getCreditHrs(){
        return creditHrs;
    }

    public Instructor getInstructor(){
        return instructor;
    }

    public List<Enrollment> getStudents(){
        return enrollments;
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

    public void setCreditHrs(int creditHrs){
        this.creditHrs=creditHrs;
    }

    public void setInstructor(Instructor instructor){
        this.instructor=instructor;
    }

    public void setEnrollments(List<Enrollment> enrollments){
        this.enrollments=enrollments;
    }
}
