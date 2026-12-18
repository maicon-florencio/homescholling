package br.com.homescholling.usecase.classroom.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Domain model for Classroom.
 * Pure Java representation - no framework annotations.
 */
public record Classroom(
    Long id,
    UUID aggregateUuid,
    String code,
    String subject,
    LocalDate startDate,
    LocalDateTime updateDate,
    LocalDate endDate
) {

    /**
     * Factory method for creating a new Classroom without ID (for persistence).
     */
    public static Classroom newInstance(UUID aggregateUuid, String code, String subject, LocalDate startDate,
                                        LocalDate endDate) {
        return new Classroom(
            null,
            aggregateUuid,
            code,
            subject,
            startDate,
            LocalDateTime.now(),
            endDate
        );
    }

    /**
     * Returns a new Classroom with updated timestamp.
     */
    public Classroom withUpdate() {
        return new Classroom(id, aggregateUuid, code, subject, startDate, LocalDateTime.now(), endDate);
    }
}