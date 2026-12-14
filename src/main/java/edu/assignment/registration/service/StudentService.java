package edu.assignment.registration.service;

import edu.assignment.registration.model.*;
import edu.assignment.registration.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentService {
    private final StudentRepository students;
    private final EnrollmentRepository enrollments;

    public StudentService(StudentRepository students, EnrollmentRepository enrollments) {
        this.students = students;
        this.enrollments = enrollments;
    }

    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return students.findAll();
    }

    @Transactional(readOnly = true)
    public List<Student> findByStatus(StudentStatus status) {
        return students.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Student> search(String name) {
        return students.findByNameContainingIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public Student findById(Long id) {
        return students.findById(id).orElseThrow(() -> new NotFoundException("Student not found: " + id));
    }

    public Student create(String name, String email, StudentStatus status) {
        String normalized = email.trim().toLowerCase();
        if (students.existsByEmailIgnoreCase(normalized))
            throw new ConflictException("Student email is already in use");
        return students.save(new Student(name.trim(), normalized, status));
    }

    public Student update(Long id, String name, String email, StudentStatus status) {
        Student student = findById(id);
        String normalized = email.trim().toLowerCase();
        students.findByEmailIgnoreCase(normalized).filter(other -> !other.getId().equals(id)).ifPresent(other -> {
            throw new ConflictException("Student email is already in use");
        });
        student.setName(name.trim());
        student.setEmail(normalized);
        if (status != null)
            student.setStatus(status);
        return students.save(student);
    }

    public void delete(Long id) {
        Student student = findById(id);
        if (enrollments.existsByStudentIdAndStatus(id, EnrollmentStatus.ACTIVE))
            throw new ConflictException("Student has active enrollments and cannot be deleted");
        if (enrollments.existsByStudentId(id))
            throw new ConflictException("Student has enrollment records and cannot be deleted");
        students.delete(student);
    }
}
