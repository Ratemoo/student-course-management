package ke.co.tracom.StudentCourseManagement.controller;

import jakarta.validation.Valid;
import ke.co.tracom.StudentCourseManagement.dto.EnrollmentRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.EnrollmentResponseDto;
import ke.co.tracom.StudentCourseManagement.service.EnrollmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<Page<EnrollmentResponseDto>> getEnrollments(Pageable pageable){
        Page<EnrollmentResponseDto> enrollments = enrollmentService.getEnrollments(pageable);
        return ResponseEntity.ok(enrollments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDto> getEnrollmentById(@PathVariable Long id){
        EnrollmentResponseDto enrollment= enrollmentService.getEnrollmentById(id);
        return ResponseEntity.ok(enrollment);
    }

    @PostMapping
    public ResponseEntity<EnrollmentResponseDto> createEnrollment(@Valid @RequestBody EnrollmentRequestDto dto){
        EnrollmentResponseDto response = enrollmentService.createEnrollment(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDto> updateEnrollment(@Valid @PathVariable Long id, @RequestBody EnrollmentRequestDto dto){
        EnrollmentResponseDto updatedEnrollment= enrollmentService.updateEnrollment(id, dto);

        return ResponseEntity.ok(updatedEnrollment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEnrollment(@PathVariable Long id){
        String response= enrollmentService.deleteEnrollment(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{search}")
    public ResponseEntity<List<EnrollmentResponseDto>> searchBySemester(@RequestParam String semester, Pageable pageable){
        return ResponseEntity.ok(enrollmentService.searchBySemester(semester, pageable));
    }
}
