package ke.co.tracom.StudentCourseManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import ke.co.tracom.StudentCourseManagement.dto.InstructorRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.InstructorResponseDto;
import ke.co.tracom.StudentCourseManagement.service.InstructorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(
            InstructorService instructorService
    ) {
        this.instructorService = instructorService;
    }


    @Operation(summary = "Create a new instructor")
    @PostMapping
    public ResponseEntity<InstructorResponseDto> createInstructor(
            @Valid @RequestBody InstructorRequestDto dto
    ) {

        InstructorResponseDto response =
                instructorService.createInstructor(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @Operation(summary = "Retrieve all instructors")
    @GetMapping
    public ResponseEntity<Page<InstructorResponseDto>> getInstructors(
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                instructorService.getInstructors(pageable)
        );
    }


    @Operation(summary = "Retrieve instructor by ID")
    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponseDto> getInstructor(
            @Parameter(description = "Instructor ID")
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                instructorService.getInstructorById(id)
        );
    }


    @Operation(summary = "Update instructor")
    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponseDto> updateInstructor(
            @PathVariable Long id,
            @Valid @RequestBody InstructorRequestDto dto
    ) {

        return ResponseEntity.ok(
                instructorService.updateInstructor(id, dto)
        );
    }


    @Operation(summary = "Delete instructor")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                instructorService.deleteInstructor(id)
        );
    }
}