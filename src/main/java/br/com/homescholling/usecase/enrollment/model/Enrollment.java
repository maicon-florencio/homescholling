package br.com.homescholling.usecase.enrollment.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Domain model for Enrollment.
 * Pure Java representation - no framework annotations.
 * When JPA is added, a separate Entity class will be created in entity/.
 */
public record Enrollment(
    Long id,
    UUID aggregateUuid,
    LocalDate startDate,
    LocalDateTime updateDate,
    LocalDate endDate,
    UUID personAggregateUuid
) {

    /**
     * Factory method for creating a new Enrollment without ID (for persistence).
     */
    public static Enrollment newInstance(UUID aggregateUuid, LocalDate startDate,
                                         LocalDate endDate, UUID personAggregateUuid) {
        return new Enrollment(
            null,
            aggregateUuid,
            startDate,
            LocalDateTime.now(),
            endDate,
            personAggregateUuid
        );
    }

    /**
     * Returns a new Enrollment with updated timestamp.
     */
    public Enrollment withUpdate() {
        return new Enrollment(id, aggregateUuid, startDate, LocalDateTime.now(), endDate, personAggregateUuid);
    }

    /**
     * Checks if the enrollment is currently active (endDate is null or in the future).
     */
    public boolean isActive() {
        return endDate == null || endDate.isAfter(LocalDate.now());
    }

    /**
     * Checks if the enrollment has ended.
     */
    public boolean isFinished() {
        return endDate != null && endDate.isBefore(LocalDate.now());
    }
}