package br.com.homescholling.usecase.academic.person.adapter.driven;

import br.com.homescholling.usecase.common.pagination.PageRequest;
import br.com.homescholling.usecase.common.pagination.PageResponse;
import br.com.homescholling.usecase.academic.person.converter.PersonConverter;
import br.com.homescholling.usecase.academic.person.model.Person;
import br.com.homescholling.usecase.academic.person.port.out.PersonOutputPort;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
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

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public PageResponse<Person> findAll(PageRequest request) {
        org.springframework.data.domain.PageRequest pageable =
            org.springframework.data.domain.PageRequest.of(request.page(), request.size(), Sort.by(request.sort()));
        Page<Person> page = jpaRepository.findAll(pageable).map(converter::toModel);

        return new PageResponse<>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.getTotalPages()
        );
    }
}