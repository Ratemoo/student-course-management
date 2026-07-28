package ke.co.tracom.StudentCourseManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;
    @NotBlank(message = "Last name is required")
    private String lastName;
    @NotBlank(message = "Registration number name is required")
    private String regNo;
    @ManyToMany
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns= @JoinColumn(name = "course_id")
    )
    private List<Course> courses = new ArrayList<>();

//    public Student(){
//    }
//
//    public Student(Long id, String firstName, String lastName, String regNo){
//        this.id=id;
//        this.firstName=firstName;
//        this.lastName=lastName;
//        this.regNo=regNo;
//    }
//
////    Getters
//    public Long getId(){
//        return id;
//    }
//
//    public String getFirstName(){
//        return firstName;
//    }
//
//    public String getLastName(){
//        return lastName;
//    }
//
//    public String getRegNo(){
//        return regNo;
//    }
//
//    // Setters
//    public void setId(Long id){
//        this.id=id;
//    }
//
//    public void setFirstName(String firstName){
//        this.firstName=firstName;
//    }
//
//    public void setLastName(String lastName){
//        this.lastName=lastName;
//    }
//
//    public void setRegNo(String regNo){
//        this.regNo=regNo;
//    }

}
