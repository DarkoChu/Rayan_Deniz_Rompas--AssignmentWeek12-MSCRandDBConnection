package edu.assignment.registration.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EnrollmentRequest(@NotNull Long studentId, @NotNull Long courseId, @NotBlank String academicYear,
        @NotBlank String term) {
}
