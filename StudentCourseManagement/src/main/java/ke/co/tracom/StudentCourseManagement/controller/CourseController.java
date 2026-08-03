package ke.co.tracom.StudentCourseManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import ke.co.tracom.StudentCourseManagement.dto.CourseRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.CourseResponseDto;
import ke.co.tracom.StudentCourseManagement.dto.StudentResponseDto;
import ke.co.tracom.StudentCourseManagement.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService=courseService;
    }

    @Operation(summary = "Retrieve all courses")
    @GetMapping
    public ResponseEntity<Page<CourseResponseDto>> getCourses(Pageable pageable){
        Page<CourseResponseDto> courses= courseService.getAllCourses(pageable);
        return ResponseEntity.ok(courses);
    }

    @Operation(summary = "Retrieve course by id")
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDto> getCourseById(@PathVariable Long id){
        CourseResponseDto course= courseService.getCourseById(id);
        return ResponseEntity.ok(course);
    }

    @Operation(summary = "Create new course")
    @PostMapping
    public ResponseEntity<CourseResponseDto> createCourse(@Valid @RequestBody CourseRequestDto dto){
        CourseResponseDto createdCourse= courseService.createCourse(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdCourse);
    }

    @Operation(summary = "Update a course by its id")
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDto> updateCourse(@Valid @PathVariable Long id, @RequestBody CourseRequestDto dto){
        CourseResponseDto updatedCourse = courseService.updateCourse(id, dto);
        return ResponseEntity.ok(updatedCourse);
    }

    @Operation(summary = "Delete a course by its id")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id){
        return ResponseEntity.ok(courseService.deleteCourse(id));
    }

    @Operation(summary = "Search course by its name or code")
    @GetMapping("/search")
    public ResponseEntity<List<CourseResponseDto>> searchCourses(@RequestParam String name, Pageable pageable){
        return ResponseEntity.ok(courseService.searchCourses(name, pageable));
    }

}
