package br.com.homescholling.usecase.academic.person.port.out;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.person.model.Person;
import java.util.Optional;
import java.util.UUID;

/**
 * Output port for Person persistence.
 * Technology-agnostic contract implemented by a driven adapter.
 */
public interface PersonOutputPort {

    /**
     * Persists a Person and returns the saved instance with its generated ID.
     */
    Person save(Person person);

    /**
     * Finds a Person by its aggregate UUID.
     */
    Optional<Person> findByAggregateUuid(UUID aggregateUuid);

    /**
     * Checks whether a document is already registered.
     */
    boolean existsByDocument(String document);

    /**
     * Checks whether a Person with the given ID exists.
     */
    boolean existsById(Long id);

    /**
     * Finds a paginated result of Persons.
     */
    PageResponse<Person> findAll(PageRequest request);
}