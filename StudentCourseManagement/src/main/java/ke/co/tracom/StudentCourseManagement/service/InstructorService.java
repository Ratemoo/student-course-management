package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.InstructorRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.InstructorResponseDto;
import ke.co.tracom.StudentCourseManagement.entity.AppUser;
import ke.co.tracom.StudentCourseManagement.entity.Instructor;
import ke.co.tracom.StudentCourseManagement.entity.Role;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.mapper.InstructorMapper;
import ke.co.tracom.StudentCourseManagement.repository.AppUserRepository;
import ke.co.tracom.StudentCourseManagement.repository.InstructorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public InstructorService(
            InstructorRepository instructorRepository,
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.instructorRepository = instructorRepository;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public InstructorResponseDto createInstructor(InstructorRequestDto dto) {

        // Create the AppUser
        AppUser user = AppUser.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .role(Role.INSTRUCTOR)
                .build();

        AppUser savedUser = appUserRepository.save(user);


        // Create Instructor
        Instructor instructor = InstructorMapper.toEntity(dto);

        instructor.setUser(savedUser);

        Instructor savedInstructor =
                instructorRepository.save(instructor);

        return InstructorMapper.toResponseDto(savedInstructor);
    }


    public Page<InstructorResponseDto> getInstructors(Pageable pageable) {

        return instructorRepository.findAll(pageable)
                .map(InstructorMapper::toResponseDto);
    }


    public InstructorResponseDto getInstructorById(Long id) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Instructor not found"
                        ));

        return InstructorMapper.toResponseDto(instructor);
    }


    public InstructorResponseDto updateInstructor(
            Long id,
            InstructorRequestDto dto
    ) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Instructor not found"
                        ));


        AppUser user = instructor.getUser();

        user.setUsername(dto.getUsername());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());

        if (dto.getPassword() != null &&
                !dto.getPassword().isBlank()) {

            user.setPassword(
                    passwordEncoder.encode(dto.getPassword())
            );
        }

        user.setRole(Role.INSTRUCTOR);

        appUserRepository.save(user);


        instructor.setStaffNo(dto.getStaffNo());

        Instructor updatedInstructor =
                instructorRepository.save(instructor);

        return InstructorMapper.toResponseDto(updatedInstructor);
    }


    public String deleteInstructor(Long id) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Instructor not found"
                        ));

        AppUser user = instructor.getUser();

        instructorRepository.delete(instructor);

        if (user != null) {
            appUserRepository.delete(user);
        }

        return "Instructor deleted successfully.";
    }
}