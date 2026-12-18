package br.com.homescholling.usecase.classroom.adapter.driven;

import br.com.homescholling.usecase.classroom.entity.ClassroomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for ClassroomEntity.
 * Infrastructure detail confined to the driven adapter package.
 */
public interface ClassroomJpaRepository extends JpaRepository<ClassroomEntity, Long> {

    boolean existsByCode(String code);
}