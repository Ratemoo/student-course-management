package ke.co.tracom.StudentCourseManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

    @Operation(summary = "Retrieve all enrollments")
    @GetMapping
    public ResponseEntity<Page<EnrollmentResponseDto>> getEnrollments(Pageable pageable){
        Page<EnrollmentResponseDto> enrollments = enrollmentService.getEnrollments(pageable);
        return ResponseEntity.ok(enrollments);
    }

    @Operation(summary = "Retrieve enrollment by its id")
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDto> getEnrollmentById(@Parameter(description = "Enrollment's id")
                                                                       @PathVariable Long id){
        EnrollmentResponseDto enrollment= enrollmentService.getEnrollmentById(id);
        return ResponseEntity.ok(enrollment);
    }

    @Operation(summary = "Create a new enrollment")
    @PostMapping
    public ResponseEntity<EnrollmentResponseDto> createEnrollment(@Parameter(description = "Enrollment details")
                                                                      @Valid @RequestBody EnrollmentRequestDto dto){
        EnrollmentResponseDto response = enrollmentService.createEnrollment(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(summary = "Update enrollment by its id")
    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDto> updateEnrollment(@Parameter(description = "Enrollment id and details")
                                                                      @Valid @PathVariable Long id, @RequestBody EnrollmentRequestDto dto){
        EnrollmentResponseDto updatedEnrollment= enrollmentService.updateEnrollment(id, dto);

        return ResponseEntity.ok(updatedEnrollment);
    }

    @Operation(summary = "Delete enrollment by its id")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEnrollment(@Parameter(description = "Enrollment id")
                                                       @PathVariable Long id){
        String response= enrollmentService.deleteEnrollment(id);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search enrollment by semester")
    @GetMapping("/{search}")
    public ResponseEntity<List<EnrollmentResponseDto>> searchBySemester(@Parameter(description = "Semester")
                                                                            @RequestParam String semester, Pageable pageable){
        return ResponseEntity.ok(enrollmentService.searchBySemester(semester, pageable));
    }
}
