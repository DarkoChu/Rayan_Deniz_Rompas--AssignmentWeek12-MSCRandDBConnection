package edu.assignment.registration.api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CourseRequest(@NotBlank String code, @NotBlank String title, @Min(1) int credits) {
}
