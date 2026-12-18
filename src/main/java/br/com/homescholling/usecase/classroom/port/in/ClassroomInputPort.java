package br.com.homescholling.usecase.classroom.port.in;

import br.com.homescholling.usecase.classroom.model.Classroom;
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
}