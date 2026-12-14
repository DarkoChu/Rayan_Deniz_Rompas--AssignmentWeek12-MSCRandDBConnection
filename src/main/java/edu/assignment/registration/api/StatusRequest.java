package edu.assignment.registration.api;

import edu.assignment.registration.model.EnrollmentStatus;
import jakarta.validation.constraints.NotNull;

public record StatusRequest(@NotNull EnrollmentStatus status) {
}
