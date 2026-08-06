package ke.co.tracom.StudentCourseManagement.repository;

import ke.co.tracom.StudentCourseManagement.entity.Student;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByUserFirstNameContainingIgnoreCaseOrUserLastNameContainingIgnoreCase(
            String firstName,
            String lastName,
            Pageable pageable
    );

}