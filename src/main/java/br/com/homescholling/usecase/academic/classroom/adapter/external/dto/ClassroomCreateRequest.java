package br.com.homescholling.usecase.academic.classroom.adapter.external.dto;

import java.time.LocalDate;

/**
 * Request DTO for creating a Classroom.
 */
public record ClassroomCreateRequest(
    String code,
    String subject,
    LocalDate startDate,
    LocalDate endDate
) {}