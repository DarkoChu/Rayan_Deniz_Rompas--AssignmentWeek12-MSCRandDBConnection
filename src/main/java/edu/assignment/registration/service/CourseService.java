package edu.assignment.registration.service;

import edu.assignment.registration.model.*;
import edu.assignment.registration.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CourseService {
    private final CourseRepository courses;
    private final EnrollmentRepository enrollments;

    public CourseService(CourseRepository courses, EnrollmentRepository enrollments) {
        this.courses = courses;
        this.enrollments = enrollments;
    }

    @Transactional(readOnly = true)
    public List<Course> findAll() {
        return courses.findAll();
    }

    @Transactional(readOnly = true)
    public List<Course> search(String title) {
        return courses.findByTitleContainingIgnoreCase(title);
    }

    @Transactional(readOnly = true)
    public Course findById(Long id) {
        return courses.findById(id).orElseThrow(() -> new NotFoundException("Course not found: " + id));
    }

    public Course create(String code, String title, int credits) {
        String normalized = code.trim().toUpperCase();
        if (courses.existsByCodeIgnoreCase(normalized))
            throw new ConflictException("Course code is already in use");
        return courses.save(new Course(normalized, title.trim(), credits));
    }

    public Course update(Long id, String code, String title, int credits) {
        Course course = findById(id);
        String normalized = code.trim().toUpperCase();
        courses.findByCodeIgnoreCase(normalized).filter(other -> !other.getId().equals(id)).ifPresent(other -> {
            throw new ConflictException("Course code is already in use");
        });
        course.setCode(normalized);
        course.setTitle(title.trim());
        course.setCredits(credits);
        return courses.save(course);
    }

    public void delete(Long id) {
        Course course = findById(id);
        if (enrollments.existsByCourseIdAndStatus(id, EnrollmentStatus.ACTIVE))
            throw new ConflictException("Course has active enrollments and cannot be deleted");
        if (enrollments.existsByCourseId(id))
            throw new ConflictException("Course has enrollment records and cannot be deleted");
        courses.delete(course);
    }
}
