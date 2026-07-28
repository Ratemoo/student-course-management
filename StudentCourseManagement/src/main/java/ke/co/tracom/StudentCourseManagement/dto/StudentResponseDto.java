package ke.co.tracom.StudentCourseManagement.dto;

public class StudentResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String regNo;

//    Getters
    public Long getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getRegNo(){
        return regNo;
    }

//    Setters
    public void setId(Long id){
        this.id=id;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public void setRegNo(String regNo){
        this.regNo=regNo;
    }
}
