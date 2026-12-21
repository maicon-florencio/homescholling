package br.com.homescholling.usecase.academic.person.service;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.person.model.Person;
import br.com.homescholling.usecase.academic.person.port.in.PersonInputPort;
import br.com.homescholling.usecase.academic.person.port.out.PersonOutputPort;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service implementing the Person creation use case.
 * Orchestrates domain validation and persistence through output ports.
 */
@Service
public class PersonService implements PersonInputPort {

    private final PersonOutputPort repository;

    public PersonService(PersonOutputPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Person create(Person person) {
        Objects.requireNonNull(person, "person is required");

        if (person.id() != null) {
            throw new IllegalArgumentException("person must not have an ID to be created");
        }
        if (repository.existsByDocument(person.document())) {
            throw new IllegalArgumentException("document already registered: " + person.document());
        }

        return repository.save(person);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<Person> findAll(PageRequest request) {
        Objects.requireNonNull(request, "request is required");
        return repository.findAll(request);
    }
}