package edu.assignment.registration.repository;

import edu.assignment.registration.model.Student;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmailIgnoreCase(String email);

    Optional<Student> findByEmailIgnoreCase(String email);

    List<Student> findByStatus(edu.assignment.registration.model.StudentStatus status);

    List<Student> findByNameContainingIgnoreCase(String name);

    boolean existsByIdAndStatus(Long id, edu.assignment.registration.model.StudentStatus status);
}
