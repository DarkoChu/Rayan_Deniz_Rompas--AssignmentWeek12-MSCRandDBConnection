package edu.assignment.registration.repository;

import edu.assignment.registration.model.*;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentIdAndCourseIdAndAcademicYearAndTerm(Long studentId, Long courseId, String academicYear,
            String term);

    boolean existsByStudentIdAndStatus(Long studentId, EnrollmentStatus status);

    boolean existsByCourseIdAndStatus(Long courseId, EnrollmentStatus status);

    boolean existsByStudentId(Long studentId);

    boolean existsByCourseId(Long courseId);

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    List<Enrollment> findByStatus(EnrollmentStatus status);
}
