package br.com.homescholling.usecase.academic.enrollment.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Domain/integration event emitted when an Enrollment is cancelled.
 * Technology-agnostic: no framework annotations or adapter dependencies.
 */
public record EnrollmentCancelledEvent(
    UUID eventId,
    UUID aggregateEnrollment,
    UUID aggregatePerson,
    String reason,
    Instant cancelledAt
) {

    public static EnrollmentCancelledEvent newInstance(UUID aggregateEnrollment,
                              UUID aggregatePerson,
                              String reason,
                              Instant cancelledAt){
        return new EnrollmentCancelledEvent(UUID.randomUUID(), aggregateEnrollment, aggregatePerson, reason, cancelledAt);
    }

}
