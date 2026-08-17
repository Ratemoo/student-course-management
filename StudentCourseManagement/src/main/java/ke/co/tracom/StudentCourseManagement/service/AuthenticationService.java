package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.AuthResponse;
import ke.co.tracom.StudentCourseManagement.dto.LoginRequest;
import ke.co.tracom.StudentCourseManagement.dto.RegisterRequest;
import ke.co.tracom.StudentCourseManagement.entity.AppUser;
import ke.co.tracom.StudentCourseManagement.entity.Role;
import ke.co.tracom.StudentCourseManagement.repository.AppUserRepository;
import ke.co.tracom.StudentCourseManagement.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public AuthenticationService(
            AuthenticationManager authenticationManager,
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    public AuthResponse register(RegisterRequest request) {

        // Check if registration number already exists
        if (userRepository.findByUsername(request.getRegNo()).isPresent()) {
            throw new IllegalArgumentException(
                    "A user with this registration number already exists"
            );
        }

        AppUser user = AppUser.builder()
                .username(request.getRegNo())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())

                // Every public registration is automatically a STUDENT
                .role(Role.STUDENT)

                .build();

        AppUser savedUser = userRepository.save(user);


        String token = jwtService.generateToken(
                new User(
                        savedUser.getUsername(),
                        savedUser.getPassword(),
                        Collections.singletonList(
                                new SimpleGrantedAuthority(
                                        "ROLE_" + savedUser.getRole().name()
                                )
                        )
                )
        );

        return new AuthResponse(token);
    }


    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getRegNo(),
                        request.getPassword()
                )
        );


        AppUser user = userRepository
                .findByUsername(request.getRegNo())
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        String token = jwtService.generateToken(
                new User(
                        user.getUsername(),
                        user.getPassword(),
                        Collections.singletonList(
                                new SimpleGrantedAuthority(
                                        "ROLE_" + user.getRole().name()
                                )
                        )
                )
        );


        return new AuthResponse(token);
    }
}