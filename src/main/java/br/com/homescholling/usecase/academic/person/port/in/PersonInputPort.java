package br.com.homescholling.usecase.academic.person.port.in;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.person.model.Person;

/**
 * Input port for Person operations.
 * Technology-agnostic contract exposed by the application layer.
 */
public interface PersonInputPort {

    /**
     * Creates and persists a new Person.
     *
     * @param person the domain model to create (must have no ID)
     * @return the persisted Person with generated ID
     */
    Person create(Person person);

    /**
     * Lists Persons in a paginated form.
     *
     * @param request pagination and sorting parameters
     * @return a paginated result of Persons
     */
    PageResponse<Person> findAll(PageRequest request);
}