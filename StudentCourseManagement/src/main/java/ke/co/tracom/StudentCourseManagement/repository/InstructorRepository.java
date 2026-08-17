package ke.co.tracom.StudentCourseManagement.repository;

import ke.co.tracom.StudentCourseManagement.entity.Instructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    Optional<Instructor> findByStaffNo(String staffNo);

    List<Instructor> findByUserFirstNameContainingIgnoreCaseOrUserLastNameContainingIgnoreCase(
            String firstName,
            String lastName,
            Pageable pageable
    );
}