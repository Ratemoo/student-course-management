package ke.co.tracom.StudentCourseManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import ke.co.tracom.StudentCourseManagement.dto.AuthResponse;
import ke.co.tracom.StudentCourseManagement.dto.LoginRequest;
import ke.co.tracom.StudentCourseManagement.dto.RegisterRequest;
import ke.co.tracom.StudentCourseManagement.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @Operation(summary = "Login details")
    @PostMapping("/login")
    public AuthResponse login(
            @Parameter(description = "Login credentials")@Valid @RequestBody LoginRequest request) {

        return authenticationService.login(request);
    }

    @Operation(summary = "Register details")
    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Parameter(description = "Register credentials") @Valid @RequestBody RegisterRequest request){
               authenticationService.register(request);

               return ResponseEntity.ok("User successfully created");
    }

}