package br.com.homescholling.usecase.academic.enrollment.adapter.external.dto;

import java.time.LocalDate;

/**
 * Request DTO for creating an Enrollment.
 */
public record EnrollmentCreateRequest(
    LocalDate startDate,
    LocalDate endDate,
    Long personId
) {}