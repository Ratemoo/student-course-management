package ke.co.tracom.StudentCourseManagement.repository;

import ke.co.tracom.StudentCourseManagement.entity.Enrollment;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {

    boolean existsByStudentIdAndCourseIdAndSemesterAndAcademicYear(
            Long studentId,
            Long courseId,
            String semester,
            String academicYear
    );

    List<Enrollment> findBySemester(String semester, Pageable pageable);
}
