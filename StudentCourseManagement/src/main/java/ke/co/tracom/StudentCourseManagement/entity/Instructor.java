package ke.co.tracom.StudentCourseManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "instructors")
@NoArgsConstructor
@AllArgsConstructor
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private AppUser user;

    @NotBlank(message = "Staff number is required")
    @Column(unique = true, nullable = false)
    private String staffNo;


    // Getters

    public Long getId() {
        return id;
    }

    public AppUser getUser() {
        return user;
    }

    public String getStaffNo() {
        return staffNo;
    }


    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }

    public void setStaffNo(String staffNo) {
        this.staffNo = staffNo;
    }
}