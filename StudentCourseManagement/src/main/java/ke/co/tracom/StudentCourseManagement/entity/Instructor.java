package ke.co.tracom.StudentCourseManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "instructors")
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private AppUser user;

    @Column(unique = true, nullable = false)
    private String staffNo;

    // Constructors

    public Instructor() {
    }

    public Instructor(Long id, AppUser user, String staffNo) {
        this.id = id;
        this.user = user;
        this.staffNo = staffNo;
    }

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