package br.com.homescholling.usecase.academic.classroom.port.out;

import br.com.homescholling.usecase.academic.classroom.model.Classroom;
import java.util.Optional;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;

/**
 * Output port for Classroom persistence.
 * Technology-agnostic contract implemented by a driven adapter.
 */
public interface ClassroomOutputPort {

    /**
     * Persists a Classroom and returns the saved instance with its generated ID.
     */
    Classroom save(Classroom classroom);

    /**
     * Checks whether a code is already registered.
     */
    boolean existsByCode(String code);

    /**
     * Checks whether a Classroom with the given ID exists.
     */
    boolean existsById(Long id);

    /**
     * Finds a paginated result of Classrooms.
     */
    PageResponse<Classroom> findAll(PageRequest request);

    /**
     * Finds a Classroom by its ID.
     */
    Optional<Classroom> findById(Long id);

    /**
     * Finds a Classroom by its aggregate UUID.
     */
    Optional<Classroom> findByAggregateUuid(java.util.UUID aggregateUuid);
}