package br.com.homescholling.usecase.academic.person.adapter.driven;

import br.com.homescholling.usecase.academic.person.entity.PersonEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for PersonEntity.
 * Infrastructure detail confined to the driven adapter package.
 */
public interface PersonJpaRepository extends JpaRepository<PersonEntity, Long> {

    Optional<PersonEntity> findByAggregateUuid(UUID aggregateUuid);

    boolean existsByDocument(String document);
}