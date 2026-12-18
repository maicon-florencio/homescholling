package br.com.homescholling.usecase.person.port.in;

import br.com.homescholling.usecase.person.model.Person;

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
}