package br.com.homescholling.usecase.person.adapter.driven;

import br.com.homescholling.usecase.person.converter.PersonConverter;
import br.com.homescholling.usecase.person.model.Person;
import br.com.homescholling.usecase.person.port.out.PersonOutputPort;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Component;

/**
 * Driven adapter implementing the PersonOutputPort with JPA persistence.
 */
@Component
public class PersonPersistenceAdapter implements PersonOutputPort {

    private final PersonJpaRepository jpaRepository;
    private final PersonConverter converter;

    public PersonPersistenceAdapter(PersonJpaRepository jpaRepository, PersonConverter converter) {
        this.jpaRepository = jpaRepository;
        this.converter = converter;
    }

    @Override
    public Person save(Person person) {
        var entity = jpaRepository.save(converter.toEntity(person));
        return converter.toModel(entity);
    }

    @Override
    public Optional<Person> findByAggregateUuid(UUID aggregateUuid) {
        return jpaRepository.findByAggregateUuid(aggregateUuid).map(converter::toModel);
    }

    @Override
    public boolean existsByDocument(String document) {
        return jpaRepository.existsByDocument(document);
    }
}