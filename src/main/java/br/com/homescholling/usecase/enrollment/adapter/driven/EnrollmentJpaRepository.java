package br.com.homescholling.usecase.enrollment.adapter.driven;

import br.com.homescholling.usecase.enrollment.entity.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for EnrollmentEntity.
 */
public interface EnrollmentJpaRepository extends JpaRepository<EnrollmentEntity, Long> {}