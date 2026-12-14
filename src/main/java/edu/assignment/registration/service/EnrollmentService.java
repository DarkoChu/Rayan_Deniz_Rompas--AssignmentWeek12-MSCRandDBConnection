package edu.assignment.registration.service;

import edu.assignment.registration.model.*;
import edu.assignment.registration.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EnrollmentService {
    private final EnrollmentRepository enrollments;
    private final StudentRepository students;
    private final CourseRepository courses;

    public EnrollmentService(EnrollmentRepository enrollments, StudentRepository students, CourseRepository courses) {
        this.enrollments = enrollments;
        this.students = students;
        this.courses = courses;
    }

    @Transactional(readOnly = true)
    public List<Enrollment> findAll() {
        return enrollments.findAll();
    }

    @Transactional(readOnly = true)
    public List<Enrollment> findByStatus(EnrollmentStatus status) {
        return enrollments.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public Enrollment findById(Long id) {
        return enrollments.findById(id).orElseThrow(() -> new NotFoundException("Enrollment not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Enrollment> byStudent(Long id) {
        requireStudent(id);
        return enrollments.findByStudentId(id);
    }

    @Transactional(readOnly = true)
    public List<Enrollment> byCourse(Long id) {
        if (!courses.existsById(id))
            throw new NotFoundException("Course not found: " + id);
        return enrollments.findByCourseId(id);
    }

    public Enrollment create(Long studentId, Long courseId, String year, String term) {
        Student student = requireStudent(studentId);
        Course course = courses.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found: " + courseId));
        if (student.getStatus() != StudentStatus.ACTIVE)
            throw new ConflictException("Only active students may register");
        String normalizedTerm = term.trim().toUpperCase();
        String normalizedYear = year.trim();
        if (enrollments.existsByStudentIdAndCourseIdAndAcademicYearAndTerm(studentId, courseId, normalizedYear,
                normalizedTerm))
            throw new ConflictException("Student is already registered for this course in this year and term");
        return enrollments.save(new Enrollment(student, course, normalizedYear, normalizedTerm));
    }

    public Enrollment updateStatus(Long id, EnrollmentStatus status) {
        Enrollment enrollment = findById(id);
        if (enrollment.getStatus() == EnrollmentStatus.COMPLETED && status == EnrollmentStatus.DROPPED)
            throw new ConflictException("Completed enrollments cannot be dropped");
        enrollment.setStatus(status);
        return enrollments.save(enrollment);
    }

    public Enrollment drop(Long id) {
        return updateStatus(id, EnrollmentStatus.DROPPED);
    }

    private Student requireStudent(Long id) {
        return students.findById(id).orElseThrow(() -> new NotFoundException("Student not found: " + id));
    }
}
