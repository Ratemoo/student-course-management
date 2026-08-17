package ke.co.tracom.StudentCourseManagement.config;

import ke.co.tracom.StudentCourseManagement.entity.AppUser;
import ke.co.tracom.StudentCourseManagement.entity.Role;
import ke.co.tracom.StudentCourseManagement.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner createAdmin(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            String adminUsername = "admin";

            // Only create the admin if one does not already exist
            if (userRepository.findByUsername(adminUsername).isEmpty()) {

                AppUser admin = AppUser.builder()
                        .username(adminUsername)
                        .password(passwordEncoder.encode("admin123"))
                        .firstName("System")
                        .lastName("Administrator")
                        .role(Role.ADMIN)
                        .build();

                userRepository.save(admin);

                System.out.println("====================================");
                System.out.println("DEFAULT ADMIN CREATED");
                System.out.println("Username: admin");
                System.out.println("Password: admin123");
                System.out.println("====================================");
            }
        };
    }
}