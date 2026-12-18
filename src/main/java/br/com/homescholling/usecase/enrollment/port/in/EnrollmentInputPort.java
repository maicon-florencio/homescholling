package br.com.homescholling.usecase.enrollment.port.in;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.enrollment.model.Enrollment;

/**
 * Input port for Enrollment operations.
 */
public interface EnrollmentInputPort {

    Enrollment create(Enrollment enrollment);

    PageResponse<Enrollment> findAll(PageRequest request);
}