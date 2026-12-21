package br.com.homescholling.usecase.academic.classroom.service;

import br.com.homescholling.usecase.academic.classroom.model.Classroom;
import br.com.homescholling.usecase.academic.classroom.port.in.ClassroomInputPort;
import br.com.homescholling.usecase.academic.classroom.port.out.ClassroomOutputPort;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service implementing the Classroom use cases.
 */
@Service
public class ClassroomService implements ClassroomInputPort {

    private final ClassroomOutputPort repository;

    public ClassroomService(ClassroomOutputPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Classroom create(Classroom classroom) {
        Objects.requireNonNull(classroom, "classroom is required");

        if (classroom.id() != null) {
            throw new IllegalArgumentException("classroom must not have an ID to be created");
        }
        if (repository.existsByCode(classroom.code())) {
            throw new IllegalArgumentException("code already registered: " + classroom.code());
        }

        return repository.save(classroom.withUpdate());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<Classroom> findAll(PageRequest request) {
        Objects.requireNonNull(request, "request is required");
        return repository.findAll(request);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Classroom> findById(Long id) {
        Objects.requireNonNull(id, "id is required");
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Classroom update(Classroom classroom) {
        Objects.requireNonNull(classroom, "classroom is required");

        if (classroom.id() == null) {
            throw new IllegalArgumentException("classroom id is required to update");
        }

        Classroom current = repository.findById(classroom.id())
            .orElseThrow(() -> new IllegalArgumentException("classroom not found: " + classroom.id()));

        boolean unchanged = java.util.Objects.equals(current.code(), classroom.code())
            && java.util.Objects.equals(current.subject(), classroom.subject());
        if (unchanged) {
            return current;
        }

        if (!java.util.Objects.equals(current.code(), classroom.code())
                && repository.existsByCode(classroom.code())) {
            throw new IllegalArgumentException("code already registered: " + classroom.code());
        }

        return repository.save(classroom.withUpdate());
    }

    @Override
    @Transactional
    public Classroom finish(UUID aggregateUuid, LocalDate endDate) {
        Objects.requireNonNull(aggregateUuid, "aggregateUuid is required");

        Classroom current = repository.findByAggregateUuid(aggregateUuid)
            .orElseThrow(() -> new IllegalArgumentException("classroom not found: " + aggregateUuid));

        if (current.endDate() != null) {
            throw new IllegalArgumentException("classroom already finished");
        }

        LocalDate effectiveEndDate = endDate != null ? endDate : LocalDate.now();
        if (current.startDate() != null && effectiveEndDate.isBefore(current.startDate())) {
            throw new IllegalArgumentException("endDate cannot be before startDate");
        }

        return repository.save(current.finish(effectiveEndDate).withUpdate());
    }
}