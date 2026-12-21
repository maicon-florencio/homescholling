package br.com.homescholling.usecase.academic.enrollment.adapter.external.dto;

import java.time.LocalDate;

/**
 * Request DTO for finishing an Enrollment.
 * endDate is optional: when null, the current date is used.
 */
public record EnrollmentFinishRequest(LocalDate endDate) {}
