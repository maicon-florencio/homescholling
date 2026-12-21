package br.com.homescholling.usecase.academic.person.converter;

import br.com.homescholling.usecase.academic.person.entity.PersonEntity;
import br.com.homescholling.usecase.academic.person.model.Person;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

/**
 * Manual converter between Person domain model and PersonEntity.
 * Keeps persistence representation isolated from the domain.
 */
@Component
public class PersonConverter {

    public PersonEntity toEntity(Person model) {
        if (model == null) {
            return null;
        }
        return new PersonEntity(
            model.id(),
            model.aggregateUuid(),
            model.firstName(),
            model.lastName(),
            model.document(),
            model.classAccessLink(),
            model.birthDate(),
            model.street(),
            model.neighborhood(),
            model.zipCode(),
            model.complement(),
            model.city(),
            model.state(),
            model.roles() != null ? new ArrayList<>(model.roles()) : null
        );
    }

    public Person toModel(PersonEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Person(
            entity.getId(),
            entity.getAggregateUuid(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getDocument(),
            entity.getClassAccessLink(),
            entity.getBirthDate(),
            entity.getStreet(),
            entity.getNeighborhood(),
            entity.getZipCode(),
            entity.getComplement(),
            entity.getCity(),
            entity.getState(),
            entity.getRoles() != null ? java.util.List.copyOf(entity.getRoles()) : java.util.List.of()
        );
    }
}