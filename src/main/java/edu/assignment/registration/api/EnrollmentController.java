package edu.assignment.registration.api;

import edu.assignment.registration.model.Enrollment;
import edu.assignment.registration.model.EnrollmentStatus;
import edu.assignment.registration.service.EnrollmentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Enrollment> all(@RequestParam(required = false) Long studentId,
            @RequestParam(required = false) Long courseId, @RequestParam(required = false) EnrollmentStatus status) {
        if (studentId != null)
            return service.byStudent(studentId);
        if (courseId != null)
            return service.byCourse(courseId);
        if (status != null)
            return service.findByStatus(status);
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Enrollment one(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment create(@Valid @RequestBody EnrollmentRequest request) {
        return service.create(request.studentId(), request.courseId(), request.academicYear(), request.term());
    }

    @PatchMapping("/{id}/status")
    public Enrollment status(@PathVariable Long id, @Valid @RequestBody StatusRequest request) {
        return service.updateStatus(id, request.status());
    }

    @PatchMapping("/{id}/drop")
    public Enrollment drop(@PathVariable Long id) {
        return service.drop(id);
    }
}
