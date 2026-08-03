package ke.co.tracom.StudentCourseManagement.controller;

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
    @GetMapping
    public ResponseEntity<Page<InstructorResponseDto>> getInstructors(Pageable pageable){
        Page<InstructorResponseDto> instructors= instructorService.getInstructors(pageable);
        return ResponseEntity.ok(instructors);
    }
    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponseDto> getInstructorById(@PathVariable Long id){
        InstructorResponseDto instructor=instructorService.getInstructorById(id);
        return ResponseEntity.ok(instructor);
    }
    @PostMapping
    public ResponseEntity<InstructorResponseDto> createInstructor(@RequestBody InstructorRequestDto dto){
        InstructorResponseDto response= instructorService.createInstructor(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponseDto> updateInstructor(@PathVariable Long id, @RequestBody InstructorRequestDto dto){
        InstructorResponseDto updatedInstructor= instructorService.updateInstructor(id, dto);
        return ResponseEntity.ok(updatedInstructor);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(@PathVariable Long id){
        return ResponseEntity.ok(instructorService.deleteInstructor(id));
    }

    @GetMapping("/{search}")
    public ResponseEntity<List<InstructorResponseDto>> searchInstructors(@RequestParam String name, Pageable pageable){
        return ResponseEntity.ok(instructorService.searchInstructors(name, pageable));
    }
}
