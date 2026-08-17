package ke.co.tracom.StudentCourseManagement.repository;

import ke.co.tracom.StudentCourseManagement.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    Optional<Instructor> findByStaffNo(String staffNo);

    Optional<Instructor> findByUserId(Long userId);
}