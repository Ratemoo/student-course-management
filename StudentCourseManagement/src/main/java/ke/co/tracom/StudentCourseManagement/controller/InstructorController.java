package ke.co.tracom.StudentCourseManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import ke.co.tracom.StudentCourseManagement.dto.InstructorRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.InstructorResponseDto;
import ke.co.tracom.StudentCourseManagement.service.InstructorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;
    public InstructorController(InstructorService instructorService){
        this.instructorService=instructorService;
    }

    @Operation(summary = "Retrieve all instructors")
    @GetMapping
    public ResponseEntity<Page<InstructorResponseDto>> getInstructors(Pageable pageable){
        Page<InstructorResponseDto> instructors= instructorService.getInstructors(pageable);
        return ResponseEntity.ok(instructors);
    }

    @Operation(summary = "Retrieve an instructor by their id")
    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponseDto> getInstructorById(@Parameter(description = "Instructor's id")
                                                                       @PathVariable Long id){
        InstructorResponseDto instructor=instructorService.getInstructorById(id);
        return ResponseEntity.ok(instructor);
    }

    @Operation(summary = "Create a new instructor")
    @PostMapping
    public ResponseEntity<InstructorResponseDto> createInstructor(@Parameter(description = "Instructor's details")
                                                                      @RequestBody InstructorRequestDto dto){
        InstructorResponseDto response= instructorService.createInstructor(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(summary = "Update an instructor by their id")
    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponseDto> updateInstructor(@Parameter(description = "Instructor's id and details")
                                                                      @PathVariable Long id, @RequestBody InstructorRequestDto dto){
        InstructorResponseDto updatedInstructor= instructorService.updateInstructor(id, dto);
        return ResponseEntity.ok(updatedInstructor);
    }

    @Operation(summary = "Delete an instructor by their id")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(@Parameter(description = "Instructor's id")
                                                       @PathVariable Long id){
        return ResponseEntity.ok(instructorService.deleteInstructor(id));
    }

    @Operation(summary = "Search an instructor by their first or last name")
    @GetMapping("/{search}")
    public ResponseEntity<List<InstructorResponseDto>> searchInstructors(@Parameter(description = "Instructor's name")
                                                                             @RequestParam String name, Pageable pageable){
        return ResponseEntity.ok(instructorService.searchInstructors(name, pageable));
    }
}
