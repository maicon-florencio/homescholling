package br.com.homescholling.usecase.academic.enrollment.service;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import br.com.homescholling.usecase.academic.enrollment.port.in.EnrollmentInputPort;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentOutputPort;
import br.com.homescholling.usecase.academic.person.port.out.PersonOutputPort;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service implementing the Enrollment use cases.
 */
@Service
public class EnrollmentService implements EnrollmentInputPort {

    private final EnrollmentOutputPort repository;
    private final PersonOutputPort personOutputPort;

    public EnrollmentService(EnrollmentOutputPort repository, PersonOutputPort personOutputPort) {
        this.repository = repository;
        this.personOutputPort = personOutputPort;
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
}