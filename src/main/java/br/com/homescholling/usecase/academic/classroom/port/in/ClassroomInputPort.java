package br.com.homescholling.usecase.academic.classroom.port.in;

import br.com.homescholling.usecase.academic.classroom.model.Classroom;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;

/**
 * Input port for Classroom operations.
 * Technology-agnostic contract exposed by the application layer.
 */
public interface ClassroomInputPort {

    /**
     * Creates and persists a new Classroom.
     */
    Classroom create(Classroom classroom);

    /**
     * Lists Classrooms in a paginated form.
     */
    PageResponse<Classroom> findAll(PageRequest request);

    /**
     * Finds a Classroom by its ID.
     */
    Optional<Classroom> findById(Long id);

    /**
     * Updates an existing Classroom.
     */
    Classroom update(Classroom classroom);

    /**
     * Finishes a classroom identified by its aggregate UUID.
     *
     * @param aggregateUuid aggregate reference of the classroom
     * @param endDate       end date, or null to use the current date
     */
    Classroom finish(UUID aggregateUuid, LocalDate endDate);
}