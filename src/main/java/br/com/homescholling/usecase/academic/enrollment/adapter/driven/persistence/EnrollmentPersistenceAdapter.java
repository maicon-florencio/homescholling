package br.com.homescholling.usecase.academic.enrollment.adapter.driven.persistence;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.enrollment.converter.EnrollmentConverter;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentOutputPort;
import br.com.homescholling.usecase.academic.person.adapter.driven.PersonJpaRepository;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

/**
 * Driven adapter implementing the EnrollmentOutputPort with JPA persistence.
 */
@Component
public class EnrollmentPersistenceAdapter implements EnrollmentOutputPort {

    private final EnrollmentJpaRepository jpaRepository;
    private final PersonJpaRepository personJpaRepository;
    private final EnrollmentConverter converter;

    public EnrollmentPersistenceAdapter(EnrollmentJpaRepository jpaRepository,
                                        PersonJpaRepository personJpaRepository,
                                        EnrollmentConverter converter) {
        this.jpaRepository = jpaRepository;
        this.personJpaRepository = personJpaRepository;
        this.converter = converter;
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        var person = personJpaRepository.getReferenceById(enrollment.personId());
        var entity = jpaRepository.save(converter.toEntity(enrollment, person));
        return converter.toModel(entity);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public Optional<Enrollment> findByAggregateUuid(UUID aggregateUuid) {
        return jpaRepository.findByAggregateUuid(aggregateUuid).map(converter::toModel);
    }

    @Override
    public PageResponse<Enrollment> findAll(PageRequest request) {
        org.springframework.data.domain.PageRequest pageable =
            org.springframework.data.domain.PageRequest.of(request.page(), request.size(), Sort.by(request.sort()));
        Page<Enrollment> page = jpaRepository.findAll(pageable).map(converter::toModel);

        return new PageResponse<>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.getTotalPages()
        );
    }
}