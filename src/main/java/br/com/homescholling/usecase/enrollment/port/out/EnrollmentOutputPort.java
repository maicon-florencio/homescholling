package br.com.homescholling.usecase.enrollment.port.out;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.enrollment.model.Enrollment;

/**
 * Output port for Enrollment persistence.
 */
public interface EnrollmentOutputPort {

    Enrollment save(Enrollment enrollment);

    PageResponse<Enrollment> findAll(PageRequest request);
}