package br.com.homescholling.usecase.academic.classroom.adapter.driven;

import br.com.homescholling.usecase.academic.classroom.entity.ClassroomEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for ClassroomEntity.
 * Infrastructure detail confined to the driven adapter package.
 */
public interface ClassroomJpaRepository extends JpaRepository<ClassroomEntity, Long> {

    boolean existsByCode(String code);

    Optional<ClassroomEntity> findByAggregateUuid(UUID aggregateUuid);
}