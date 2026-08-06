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
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private AppUser user;
    @NotBlank(message = "Registration number name is required")
    private String regNo;
    @OneToMany(mappedBy = "student")
    private List<Enrollment> enrollments=new ArrayList<>();

    public Student(){
    }

    public Student(Long id, String firstName, String lastName, String regNo){
        this.id=id;
        this.regNo=regNo;
    }

//    Getters
    public Long getId(){
        return id;
    }

    public AppUser getUser(){
        return user;
    }
    public String getRegNo(){
        return regNo;
    }

    public List<Enrollment> getEnrollments(){
        return enrollments;
    }

    // Setters
    public void setId(Long id){
        this.id=id;
    }

    public void setUser(AppUser user){
        this.user=user;
    }
    public void setRegNo(String regNo){
        this.regNo=regNo;
    }

    public void setEnrollments(List<Enrollment> enrollments){
        this.enrollments=enrollments;
    }

}
