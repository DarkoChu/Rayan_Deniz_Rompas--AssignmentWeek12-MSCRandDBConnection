package edu.assignment.registration.api;

import edu.assignment.registration.model.StudentStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record StudentRequest(@NotBlank String name, @NotBlank @Email String email, StudentStatus status) {
}
