package ke.co.tracom.StudentCourseManagement.service;

import ke.co.tracom.StudentCourseManagement.dto.InstructorRequestDto;
import ke.co.tracom.StudentCourseManagement.dto.InstructorResponseDto;
import ke.co.tracom.StudentCourseManagement.dto.StudentRequestDto;
import ke.co.tracom.StudentCourseManagement.entity.Instructor;
import ke.co.tracom.StudentCourseManagement.exception.ResourceNotFoundException;
import ke.co.tracom.StudentCourseManagement.mapper.InstructorMapper;
import ke.co.tracom.StudentCourseManagement.repository.InstructorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public Page<InstructorResponseDto> getInstructors(Pageable pageable) {
        return instructorRepository
                .findAll(pageable)
                .map(InstructorMapper::toResponseDto);

    }

    public InstructorResponseDto getInstructorById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));

        return InstructorMapper.toResponseDto(instructor);
    }

    public InstructorResponseDto createInstructor(InstructorRequestDto dto){
        Instructor instructor= InstructorMapper.toEntity(dto);

        Instructor savedInstructor= instructorRepository.save(instructor);

        return InstructorMapper.toResponseDto(savedInstructor);
    }

    public InstructorResponseDto updateInstructor(Long id, InstructorRequestDto dto){
        Instructor instructor= instructorRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Instructor not found"));

        instructor.setFirstName(dto.getFirstName());
        instructor.setLastName(dto.getLastName());
        instructor.setEmail(dto.getEmail());

        Instructor updatedInstructor = instructorRepository.save(instructor);

        return InstructorMapper.toResponseDto(updatedInstructor);


    }

    public String deleteInstructor(Long id){
        Instructor instructor= instructorRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Instructor not found"));

        instructorRepository.delete(instructor);

        return "Instructor deleted successfully";
    }

    public List<InstructorResponseDto> searchInstructors(String name, Pageable pageable){
        return instructorRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name, pageable)
                .stream()
                .map(InstructorMapper::toResponseDto)
                .toList();
    }
}