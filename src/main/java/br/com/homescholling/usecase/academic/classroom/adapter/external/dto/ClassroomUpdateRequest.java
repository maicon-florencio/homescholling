package br.com.homescholling.usecase.academic.classroom.adapter.external.dto;

import java.time.LocalDate;

/**
 * Request DTO for updating an existing Classroom.
 * Identity fields (id, aggregateUuid) are not part of the payload.
 */
public record ClassroomUpdateRequest(
    String code,
    String subject,
    LocalDate startDate,
    LocalDate endDate
) {}