package edu.assignment.registration.repository;

import edu.assignment.registration.model.Course;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByCodeIgnoreCase(String code);

    Optional<Course> findByCodeIgnoreCase(String code);

    List<Course> findByTitleContainingIgnoreCase(String title);
}
