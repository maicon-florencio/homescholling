package br.com.homescholling.usecase.academic.enrollmentassignment.adapter.driven;

import br.com.homescholling.usecase.academic.enrollmentassignment.entity.EnrollmentAssignmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for EnrollmentAssignmentEntity.
 */
public interface EnrollmentAssignmentJpaRepository extends JpaRepository<EnrollmentAssignmentEntity, Long> {}