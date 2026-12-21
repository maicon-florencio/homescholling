package br.com.homescholling.usecase.academic.enrollmentassignment.model;

import br.com.homescholling.usecase.academic.enrollmentassignment.enumeration.EnrollmentAssignmentStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Domain model for EnrollmentAssignment.
 * Pure Java representation - no framework annotations.
 */
public record EnrollmentAssignment(
    Long id,
    UUID aggregateUuid,
    Long classroomId,
    Long enrollmentId,
    LocalDate createDate,
    LocalDateTime updateDate,
    LocalDate endDate,
    EnrollmentAssignmentStatus status
) {

    public EnrollmentAssignment{
        Objects.requireNonNull(classroomId, "classroomId is required");
        Objects.requireNonNull(enrollmentId, "enrollmentId is required");
        status = status != null ? status : EnrollmentAssignmentStatus.PENDING;
        if (endDate != null && createDate != null && endDate.isBefore(createDate)) {
            throw new IllegalArgumentException("endDate cannot be before createDate");
        }
    }

    /**
     * Constructor without status, defaulting to PENDING.
     */
    public EnrollmentAssignment(Long id, UUID aggregateUuid, Long classroomId, Long enrollmentId,
                                LocalDate createDate, LocalDateTime updateDate, LocalDate endDate) {
        this(id, aggregateUuid, classroomId, enrollmentId, createDate, updateDate, endDate,
             EnrollmentAssignmentStatus.PENDING);
    }

    /**
     * Factory method for creating a new EnrollmentAssignment without ID (for persistence).
     */
    public static EnrollmentAssignment newInstance(UUID aggregateUuid, Long classroomId, Long enrollmentId,
                                                    LocalDate endDate) {
        return newInstance(aggregateUuid, classroomId, enrollmentId, endDate, EnrollmentAssignmentStatus.PENDING);
    }

    public static EnrollmentAssignment newInstance(UUID aggregateUuid, Long classroomId, Long enrollmentId,
                                                    LocalDate endDate, EnrollmentAssignmentStatus status) {
        return new EnrollmentAssignment(
            null,
            aggregateUuid,
            classroomId,
            enrollmentId,
            LocalDate.now(),
            LocalDateTime.now(),
            endDate,
            status
        );
    }

    /**
     * Returns a new EnrollmentAssignment with updated timestamp.
     */
    public EnrollmentAssignment withUpdate() {
        return new EnrollmentAssignment(id, aggregateUuid, classroomId, enrollmentId, createDate,
                LocalDateTime.now(), endDate, status);
    }

    /**
     * Checks if the assignment is currently active (endDate is null or in the future).
     */
    public boolean isActive() {
        return endDate == null || endDate.isAfter(LocalDate.now());
    }

    /**
     * Checks if the assignment has ended.
     */
    public boolean isFinished() {
        return endDate != null && endDate.isBefore(LocalDate.now());
    }
}
