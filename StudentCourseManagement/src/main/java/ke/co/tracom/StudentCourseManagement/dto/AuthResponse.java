package ke.co.tracom.StudentCourseManagement.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {

    private String token;

//    Getters
    public String getToken(){
        return token;
    }

//    Setters
    public void setToken(String token){
        this.token=token;
    }
}
