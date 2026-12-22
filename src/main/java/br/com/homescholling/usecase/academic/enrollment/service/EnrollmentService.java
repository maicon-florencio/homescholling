package br.com.homescholling.usecase.academic.enrollment.service;

import br.com.homescholling.usecase.academic.enrollment.event.EnrollmentCancelledEvent;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentCancelledEventPublisherOutputPort;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import br.com.homescholling.usecase.academic.enrollment.port.in.EnrollmentInputPort;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentOutputPort;
import br.com.homescholling.usecase.academic.person.port.out.PersonOutputPort;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Objects;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service implementing the Enrollment use cases.
 */
@Service
public class EnrollmentService implements EnrollmentInputPort {

    private final EnrollmentOutputPort repository;
    private final PersonOutputPort personOutputPort;
    private final EnrollmentCancelledEventPublisherOutputPort publisherOutputPort;

    public EnrollmentService(EnrollmentOutputPort repository, PersonOutputPort personOutputPort, EnrollmentCancelledEventPublisherOutputPort publisherOutputPort) {
        this.repository = repository;
        this.personOutputPort = personOutputPort;
        this.publisherOutputPort = publisherOutputPort;
    }

    @Override
    @Transactional
    public Enrollment create(Enrollment enrollment) {
        Objects.requireNonNull(enrollment, "enrollment is required");

        if (enrollment.id() != null) {
            throw new IllegalArgumentException("enrollment must not have an ID to be created");
        }
        if (!personOutputPort.existsById(enrollment.personId())) {
            throw new IllegalArgumentException("person not found: " + enrollment.personId());
        }

        return repository.save(enrollment.withUpdate());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<Enrollment> findAll(PageRequest request) {
        Objects.requireNonNull(request, "request is required");
        return repository.findAll(request);
    }

    @Override
    @Transactional
    public Enrollment finish(UUID aggregateUuid, LocalDate endDate) {
        Objects.requireNonNull(aggregateUuid, "aggregateUuid is required");

        Enrollment current = repository.findByAggregateUuid(aggregateUuid)
            .orElseThrow(() -> new IllegalArgumentException("enrollment not found: " + aggregateUuid));

        if (current.endDate() != null) {
            throw new IllegalArgumentException("enrollment already finished");
        }

        LocalDate effectiveEndDate = endDate != null ? endDate : LocalDate.now();
        if (current.startDate() != null && effectiveEndDate.isBefore(current.startDate())) {
            throw new IllegalArgumentException("endDate cannot be before startDate");
        }
        EnrollmentCancelledEvent event =
                    EnrollmentCancelledEvent.newInstance(current.aggregateUuid(),
                            current.aggregateUuid(), "Pagamento não autorizado",
                            effectiveEndDate.atStartOfDay(ZoneId.of("America/Sao_Paulo")).toInstant() );
        publisherOutputPort.publish(event);

        return repository.save(current.finish(effectiveEndDate));
    }
}