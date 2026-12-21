package br.com.homescholling.usecase.academic.classroom.adapter.external.dto;

import java.time.LocalDate;

/**
 * Request DTO for finishing a Classroom.
 * endDate is optional: when null, the current date is used.
 */
public record ClassroomFinishRequest(LocalDate endDate) {}