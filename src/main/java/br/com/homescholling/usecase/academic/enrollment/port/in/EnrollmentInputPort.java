package br.com.homescholling.usecase.academic.enrollment.port.in;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Input port for Enrollment operations.
 */
public interface EnrollmentInputPort {

    Enrollment create(Enrollment enrollment);

    PageResponse<Enrollment> findAll(PageRequest request);

    /**
     * Finishes an enrollment identified by its aggregate UUID.
     *
     * @param aggregateUuid aggregate reference of the enrollment
     * @param endDate       end date, or null to use the current date
     */
    Enrollment finish(UUID aggregateUuid, LocalDate endDate);
}