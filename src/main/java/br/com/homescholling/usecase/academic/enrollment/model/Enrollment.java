package br.com.homescholling.usecase.academic.enrollment.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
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
    Long personId
) {

    public Enrollment{
        Objects.requireNonNull(startDate, "startDate is required");
        Objects.requireNonNull(personId, "personId is required");
        if (endDate != null && endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("endDate cannot be before startDate");
        }
    }

    /**
     * Factory method for creating a new Enrollment without ID (for persistence).
     */
    public static Enrollment newInstance(UUID aggregateUuid, LocalDate startDate,
                                         LocalDate endDate, Long personId) {
        return new Enrollment(
            null,
            aggregateUuid,
            startDate,
            LocalDateTime.now(),
            endDate,
            personId
        );
    }

    /**
     * Returns a new Enrollment with updated timestamp.
     */
    public Enrollment withUpdate() {
        return new Enrollment(id, aggregateUuid, startDate, LocalDateTime.now(), endDate, personId);
    }

    /**
     * Returns a new Enrollment finished at the given date, preserving its identity.
     */
    public Enrollment finish(LocalDate endDate) {
        return new Enrollment(id, aggregateUuid, startDate, LocalDateTime.now(), endDate, personId);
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