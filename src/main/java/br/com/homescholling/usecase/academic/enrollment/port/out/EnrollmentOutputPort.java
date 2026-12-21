package br.com.homescholling.usecase.academic.enrollment.port.out;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import java.util.Optional;
import java.util.UUID;

/**
 * Output port for Enrollment persistence.
 */
public interface EnrollmentOutputPort {

    Enrollment save(Enrollment enrollment);

    /**
     * Checks whether an Enrollment with the given ID exists.
     */
    boolean existsById(Long id);

    /**
     * Finds an Enrollment by its aggregate UUID.
     */
    Optional<Enrollment> findByAggregateUuid(UUID aggregateUuid);

    PageResponse<Enrollment> findAll(PageRequest request);
}