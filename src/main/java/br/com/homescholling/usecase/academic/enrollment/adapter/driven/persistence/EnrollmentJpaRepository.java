package br.com.homescholling.usecase.academic.enrollment.adapter.driven.persistence;

import br.com.homescholling.usecase.academic.enrollment.entity.EnrollmentEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for EnrollmentEntity.
 */
public interface EnrollmentJpaRepository extends JpaRepository<EnrollmentEntity, Long> {

    Optional<EnrollmentEntity> findByAggregateUuid(UUID aggregateUuid);
}