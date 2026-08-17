package ke.co.tracom.StudentCourseManagement.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {

    private String token;

    // Getter

    public String getToken() {
        return token;
    }

    // Setter

    public void setToken(String token) {
        this.token = token;
    }
}