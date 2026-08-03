package ke.co.tracom.StudentCourseManagement.repository;

import ke.co.tracom.StudentCourseManagement.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
